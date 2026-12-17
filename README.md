# An Addon that adds Femboy trait to MCA Reborn.

## Key detail:
* Femboy can spawn naturally with very rare chance. You can see them with female clothes and hair.
* Femboy will speak in female voice. You can also remove it in config file of this mod.
* Femboy can be attracted to any gender, meaning you can crack your lovelei femboi best friend even if you are a guy.

![Screenshot](screenshot/femboy1.png)

## Dependencies:
* Minecraft 1.21.1 (NeoForge/Fabric)
* MCA Reborn >=7.8.1

## Development:
* Any contribution is welcome. You can suggest new feature, report bug or create pull request.
* [Kotlin branch available](https://github.com/tranthienlong675/Minecraft-Femboy-Come-Alive/tree/main)

## How to clone and hack this project by myself (Beginner friendly):
I'd suggest you to fork this project and clone your fork to your computer in case you want to create pull request, or you can simply clone this project if you don't really care about contribution at this moment.

I'm not going to teach you about setup your dev environment because you should watch Youtube instead. In this case, I'll use Intellij Idea (The easiest software for Java/Kotlin development with free version)

Open the project in Intellij and wait for it to install everything (Might take half of an hour with slow internet).

Before you run it, you need to install MCA Reborn jar file first in [here](https://www.curseforge.com/minecraft/mc-mods/minecraft-comes-alive-reborn/files/all?page=1&pageSize=20&showAlphaFiles=hide), one for Fabric and one for NeoForge. Because of the way I implement, the mod won't install MCA Reborn automatically. You should either install the newest version (please check it carefully. You can't install MCA Reborn for Minecraft 26 and expect it to work on Minecraft 1.21.1) or read the `gradle.properties` file. 

Now go back to Intellij and run our client by clicking the Run button or using these command (depended on with loader you want to run)
```
#For Fabric
./gradlew fabric:runClient

#For NeoForge
./gradlew neoforge:runClient
```

Because we haven't add MCA Reborn jar file yet, the client will probably crash. Now add the jar file that you have installed to `fabric/run/mods` or `neoforge/run/mods` and you're good to go.

## Message
This is totally a meme, or funny project without much seriousness. However, the effort in it is so "absurd". I spent days to understand MCA Reborn codebase, test features, init project and fix bugs, even draw the icon by myself. This is the first time I public a project so I was kinda nervous. I got extremely upset just 1 day after 1.0.0 release because I immediately got negative feedback. The fact that MCA Reborn's official Discord moderator called my addon offensive like damnnnn. 

I don't might if my project is flop. But I ask if Femboy is something offensive? Like something that if an employer looks at my github and saw this shit, will he never look at me with a straight face again? Because I always think we're all chill with it. I saw people joke about femboy. I even saw a guy on discord ask for femboy in MCA. We have never be serious with it, right? I'm not even love femboy. I'm not a western guy. I was just 20 and learned English as my secondary language. I was too young or too shallow to understand the cultures around femboy and shits. I learn programming and love hacking software, including Minecraft mod like MCA Reborn. I downloaded the source code, added some features, even had accepted pull request. Then this project made me burned out like charcoal.

But seems like you guy pretty love this addon. I just checked it on [CurseForge](https://www.curseforge.com/minecraft/mc-addons/femboy-come-alive) after a month and it already got more than 100 downloads. So I came back with new update to make it compatible with newest MCA Reborn version after month of doing nothing. 1.20.1 version coming soon.

## Do this meme project really help me learn anything?
Yes, beside how to write Minecraft mod, I have learned a lot about Gradle. After fighting with Gradle in half of development time, I have learn about Maven repository, translating groovy to kts, dependency implementation, version management, how to public a open source project, etc...
