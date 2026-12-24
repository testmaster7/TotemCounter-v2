"""Rebuild a selected version with a JDK and a matching Minecraft/Fabric classpath."""
import os,sys,subprocess,shutil,zipfile
from pathlib import Path
from generate import versions,generate,ROOT
if len(sys.argv)!=4 or sys.argv[1] not in versions:
    sys.exit("python rebuild.py <version> <classpath> <fabric-api.jar>")
v,cp,api=sys.argv[1:]
d=ROOT/'build'/v
if d.exists():shutil.rmtree(d)
generate(v,d)
with zipfile.ZipFile(api) as z:
    name=next(s for s in z.namelist() if 'fabric-key-binding-api-' in s or 'fabric-key-mapping-api-' in s)
    (d/'keys.jar').write_bytes(z.read(name))
target='25' if v.startswith('26.') else '21'
def run(*args):subprocess.run(args,check=True)
for sub in ['classes','tests']:(d/sub).mkdir()
run('javac','--release',target,'-proc:none','-encoding','UTF-8','-cp',cp+os.pathsep+str(d/'keys.jar'),'-d',d/'classes',*sorted((d/'src').rglob('*.java')))
run('javac','--release',target,'-encoding','UTF-8','-cp',d/'classes','-d',d/'tests',ROOT/'test/Test.java')
run('java','-ea','-cp',os.pathsep.join(str(d/s) for s in ['classes','tests']),'v2.Test')
run('jar','cf',d/f'TotemCounter-v2.2.0-{v}.jar','-C',d/'classes','.','-C',d/'res','.')
