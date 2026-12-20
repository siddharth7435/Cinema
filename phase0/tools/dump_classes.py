#!/usr/bin/env python3
"""Enumerate classes/methods/strings from an APK's DEX files using Androguard."""
import sys, os, json, logging
logging.disable(logging.CRITICAL)

from androguard.core.dex import DEX

APK = sys.argv[1]
OUT = sys.argv[2]
os.makedirs(OUT, exist_ok=True)

dex_files = []
with __import__('zipfile').ZipFile(APK) as z:
    for n in z.namelist():
        if n.startswith('classes') and n.endswith('.dex'):
            p = os.path.join(OUT, '_dex', n)
            os.makedirs(os.path.dirname(p), exist_ok=True)
            with open(p, 'wb') as f:
                f.write(z.read(n))
            dex_files.append(p)

summary = {}
all_classes = []
for p in sorted(dex_files):
    d = DEX(open(p, 'rb').read())
    classes = []
    for c in d.get_classes():
        name = c.get_name()
        classes.append({
            'name': name,
            'super': c.get_superclassname(),
            'access': c.get_access_flags_string(),
            'methods': [m.get_name() + m.get_descriptor() for m in c.get_methods()],
            'fields': [f.get_name() + ':' + f.get_descriptor() for f in c.get_fields()],
        })
    summary[p] = len(classes)
    all_classes.extend(classes)
    print(p, len(classes))

with open(os.path.join(OUT, 'classes.json'), 'w') as f:
    json.dump(all_classes, f)
print('TOTAL', len(all_classes))
