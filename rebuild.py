"""Build from a local Fabric installation using JDK 21 and Python 3.10+."""
from pathlib import Path
import sys,subprocess,os,shutil

if len(sys.argv)!=4:
    sys.exit('python rebuild.py <client-intermediary.jar> <launcher-libraries-directory> <modmenu.jar>')
client,libs,menu=map(lambda p:Path(p).resolve(),sys.argv[1:])
os.chdir(Path(__file__).parent)
paths=[client,menu]
for prefix in ['fabric-loader-','sponge-mixin-','authlib-','brigadier-','datafixerupper-','fastutil-','gson-','guava-','joml-','netty-buffer-','netty-common-']:
    choices=[p for p in libs.rglob(prefix+'*.jar') if p.name[len(prefix)].isdigit() and not p.name.endswith(('-sources.jar','-javadoc.jar'))]
    if not choices:sys.exit('Missing '+prefix+'*.jar')
    paths.append(max(choices,key=lambda p:p.stat().st_mtime))
for p in paths:
    if not p.is_file():sys.exit('Missing '+str(p))
    print(p)
def run(*args):subprocess.run(args,check=True)
for name in ['build/classes','build/test']:
    if Path(name).exists():shutil.rmtree(name)
    Path(name).mkdir(parents=True)
run('javac','--release','21','-encoding','UTF-8','-proc:none','-cp',os.pathsep.join(map(str,paths)),'-d','build/classes',*Path('src').rglob('*.java'))
run('javac','--release','21','-cp','build/classes','-d','build/test','test/Test.java')
run('java','-ea','-cp',os.pathsep.join(['build/classes','build/test']),'v2.Test')
run('jar','cf','TotemCounter-v2.1.2-1.21.11.jar','-C','build/classes','.','-C','res','.')
