// Writes the version file that the website reads to tell installed apps about an update.
import fs from 'node:fs';import path from 'node:path';
const directory=process.argv[2];if(!directory)throw Error('Pass the release asset directory');
const properties=fs.readFileSync('android/version.properties','utf8');
const version=/^versionName=(.+)$/m.exec(properties)?.[1].trim();
const buildNumber=Number(/^versionCode=(\d+)/m.exec(properties)?.[1]);
if(!version||!buildNumber)throw Error('Invalid android/version.properties');
const notes=fs.readFileSync('android/release-notes.txt','utf8').replace(/\r/g,'').trim();
fs.writeFileSync(path.join(directory,'android-release.json'),JSON.stringify({version,buildNumber,notes})+'\n');
