# An Addon that adds Femboy trait to MCA Reborn.

## Key detail:
* Femboy can spawn naturally with very rare chance. You can see them with female clothes and hair.
* Femboy will speak in female voice. You can also remove it in config file of this mod.
* Femboy can be attracted to any gender, meaning you can crack your lovelei femboi best friend even if you are a guy.

![Screenshot](screenshot/femboy1.png)

## Dependencies:
* Minecraft 1.21.1 Fabric
* MCA Reborn >=7.7.3-1.20.1

## Development:
* Any contribution is welcome. You can suggest new feature, report bug or create pull request.
* [Kotlin branch available](https://github.com/tranthienlong675/Minecraft-Femboy-Come-Alive/tree/main)

## How to clone and hack this project by myself (Beginner friendly):
I'd suggest you to fork this project and clone your fork to your computer in case you want to create pull request, or you can simply clone this project if you don't really care about contribution at this moment.

I'm not going to teach you about setup your dev environment because you should watch Youtube instead. In this case, I'll use Intellij Idea (The easiest software for Java/Kotlin development with free version)

Open the project in Intellij and wait for it to install everything (Might take half of an hour with slow internet).

Now just click the Run button or use this command
```
./gradlew runClient
```

## This project is Fabric only? Why not making it multiloader?

I tried make it multiloader at first, but I realized that Conczin didn't provide common artifact for 1.20.1, and MCA Reborn 1.20.1 jar files are universal with Fabric and Forge are packaged in the same mod, making it impossible to make multiloader addon.

That why I gave up and chose single loader instead. Hopefully the codebase is small and porting from Fabric to Forge is easy.