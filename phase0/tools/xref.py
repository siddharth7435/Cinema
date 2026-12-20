#!/usr/bin/env python3
"""Find classes/methods that reference given string constants."""
import sys, logging
logging.disable(logging.CRITICAL)
from loguru import logger
logger.remove()
from androguard.core.dex import DEX
from androguard.core.analysis.analysis import Analysis

APK = sys.argv[1]
NEEDLES = sys.argv[2:]

import zipfile
dexs = []
with zipfile.ZipFile(APK) as z:
    for n in sorted(z.namelist()):
        if n.startswith('classes') and n.endswith('.dex'):
            dexs.append(DEX(z.read(n)))
dx = Analysis()
for d in dexs:
    dx.add(d)
print("building xref...", file=sys.stderr)
dx.create_xref()
print("xref done", file=sys.stderr)

for s in dx.get_strings():
    val = s.get_value()
    for needle in NEEDLES:
        if needle.lower() in val.lower():
            xrefs = s.get_xref_from()
            print("=" * 90)
            print("STRING:", repr(val)[:300])
            print("  xref count:", len(xrefs))
            seen = set()
            for cls, meth in xrefs:
                cname = cls.get_vm_class().get_name() if hasattr(cls, 'get_vm_class') else getattr(cls, 'name', str(cls))
                mname = meth.get_name() if hasattr(meth, 'get_name') else getattr(meth, 'name', str(meth))
                key = (cname, mname)
                if key in seen:
                    continue
                seen.add(key)
                print("   ", cname, "->", mname)
            break
