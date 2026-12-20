#!/usr/bin/env python3
"""Decompile specific classes with Androguard's DAD decompiler."""
import sys, os, logging
logging.disable(logging.CRITICAL)
try:
    from loguru import logger
    logger.remove()
except Exception:
    pass
from androguard.core.dex import DEX
from androguard.core.analysis.analysis import Analysis
from androguard.decompiler.decompiler import DecompilerDAD

APK = sys.argv[1]
OUTDIR = sys.argv[2]
TARGETS = sys.argv[3:]
os.makedirs(OUTDIR, exist_ok=True)

import zipfile
dexs = []
with zipfile.ZipFile(APK) as z:
    for n in sorted(z.namelist()):
        if n.startswith('classes') and n.endswith('.dex'):
            d = DEX(z.read(n))
            dexs.append((n, d))

dx = Analysis()
for _, d in dexs:
    dx.add(d)

for target in TARGETS:
    found = False
    for name, d in dexs:
        for c in d.get_classes():
            if c.get_name() == target:
                try:
                    dec = DecompilerDAD(d, dx)
                    src = dec.get_source_class(c)
                except Exception as e:
                    src = "// DECOMPILER ERROR: %r" % (e,)
                fn = os.path.join(OUTDIR, target.strip('L;').replace('/', '_') + '.java')
                with open(fn, 'w') as f:
                    f.write(src if src else "// no source")
                print("OK", target, len(src or ''), fn)
                found = True
                break
        if found:
            break
    if not found:
        print("NOTFOUND", target)
