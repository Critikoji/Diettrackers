# Integrating CSEE Gitlab to VSCode
Hello there! This will be a temporary file that will be deleted once everyone can get their IDE's linked to the Gitlab Repository! Command line can be a bit daunting to use when you integrate it with GitLab as you constantly have to write certain commands to achieve desired result and even that can be a pain. So why not make your life easier by making the changes in an IDE like VSCode?  Well in this tutorial, I'll be covering exactly that. No more wasting time just follow these instructions and see if it achieves the desired result!

## 1st Phase: Setting up a SSH Key
1. Go to the command line. You must use either **Git Bash** or **Powershell** do not use the basic **Command Prompt** or it's **Administrator Version**
2. Write in the command `ssh-keygen` to generate an SSH Key. If it already exists you can overwrite it 

---
It should say something like this     
```
Generating public/private ed25519 key pair. 
Enter file in which to save the key (/c/Users/<name>/.ssh/id_ed23219): |
```

Press Enter 3 times  

Twice  
> `Enter passphrase for "/c/Users/<name>/.ssh/id_ed23219" (empty for no passphrase): |`

Thrice
>`Enter same passphrase again: |`

Result
> ```
> Your identification has been saved  in /c/Users/<name>/.ssh/id_ed23219
> `Your public key has been saved in /c/Users/<name>/.ssh/id_ed23219.pub
> The key fingerprint is:
> SHA256:e6RA+6co3KFteVEq3WycI7qT5KsmxdjOmDov <name@username>`
> The key's randomart image is:  
> +--[ED23219 256]--+  
>| . .oE           |  
>|o +ooo           | 
>|.*.=o .          |  
>|+o=  . .         |  
>|Oo    o S .      |  
>|X=o  o o =       |  
>|@O. + . = o      |  
>|*o=+   . o       |  
>|*+.              |  
>+----[SHA256]-----+  

Check the if the directory has the SSH Key signature. Copy the directory at this section unto your file explorer URL Address.

`/c/Users/<name>/.ssh/`

Here's an example  
<a href="https://imgbb.com/"><img src="https://i.ibb.co/TDgP16J6/image-2025-10-19-233751359.png" alt="image-2025-10-19-233751359" border="0"></a>

Once you get there you should see a **file** with an id or a name and a **Microsoft Publisher file** with the same name. Click on the **file** and open it via **Notepad** or any other available txt formats.

If you notice that the text does not include a `ssh-` signature then it will not work when you add it unto gitlab. In short if it looks like this with no signature it will not renew

```
-----BEGIN OPENSSH PRIVATE KEY-----
t2ZpZ211c210dC12MQAAAAJGaXJzdAAAAEZpcnN0ZAAAAAAAAAIAAAAMwAAAAtzc2gtZW
QyNTUxOQAAACCNTGsEH60YhOIq57Zi9bgUt0seQlSRE6+iHjB74NMt3AAAAJAc5rTEHOa0
xAAAAAtzc2gtZWQyNTUxOQAAACCNTGsEH60YhOIq57Zi9bgUt0seQlSRE6+iHjB74NMt3A
AAAEAnRpDqr3VsZUfcdUbk8nf6h6yiU97PKHNHwPQVTywypY1MawQfrRiE4irntmL1uBS3
Sx5CVJETr6IeMHvg0y3cAAAACmtlbHZpQENyaXQBAgM=
-----END OPENSSH PRIVATE KEY-----
```

Should look something like this with the ssh signature and the username title at the end  
`ssh-ed23219 g9tYV8aW9jZ29iNlFvU29tM2V4Z0xlaWl5Z2t4S2F6WWhpZ0lqS2R5Wmpm<name>@<username>`

---

3. To achieve the desired result, Go back to the Powershell and concatenate the **file** to do this use the `cat` command. and copy the public key path e.g. this part

> `Your public key has been saved in /c/Users/<name>/.ssh/id_ed23219.pub`   

copy the path or the `/c/Users/<name>/.ssh/id_ed23219.pub` section

and then cat it like this  
``cat /c/Users/<name>/.ssh/id_ed23219.pub`` 

It should generate the SSH key with the signature! If not ask me any questions and I'll see what I can do :)


## 2nd Phase: Renewing the SSH Key and Creating a Personal Access Token
### Renewing SSH Key
1) Sign in to your CSEE Gitlab account on the website and enter your login details!
https://cseegit.essex.ac.uk/users/sign_in 
2) Select your current project it should be formatted like this: `25-26 CE201-col / 25-26_CE201-col_team26
`
3) Then click on your **Profile** then **Preferences**  
<a href="https://imgbb.com/"><img src="https://i.ibb.co/4ZvRdk1x/image-2025-10-19-225926863.png" alt="image-2025-10-19-225926863" border="0" width=200></a>  
4. Then find and click on **SSH Keys** section  
5. Then click on **Add SSH Key**  
6. You want to copy your SSH Key that you just generated on your Powershell. This part  
 `ssh-ed23219 g9tYV8aW9jZ29iNlFvU29tM2V4Z0xlaWl5Z2t4S2F6WWhpZ0lqS2R5Wmpm<name>@<username>`  
7. As you can see it instanteously generated your **Title** which means the SSH Key is valid.   
8. Set the **Usage Type** to **Authentication and Signing**  
9. Set the **Expiration Date** to whenever you like (though I'd reccommend at the end of 2026)

### Creating Access Tokens
Once you've done the **Renewing SSH Key** steps you can move unto here. The access tokens authenticates the GitLab's API which allows you to be connected to the correct repository! Here's how to make them 

1. Click on your **Profile** >> **Preferences**  
<a href="https://imgbb.com/"><img src="https://i.ibb.co/4ZvRdk1x/image-2025-10-19-225926863.png" alt="image-2025-10-19-225926863" border="0" width=200></a>  
2. Click on **Access Tokens** >> **Add Token**  
3. **Token name** is optional but you can write this `VsCode GitLab Integration Plugin`.   
4. **Tick all of the Scopes for admin access** (This part is crucial if you want to edit the repository)  
5. Now it should give you the Token Password  

<a href="https://ibb.co/nM6t9dvp"><img src="https://i.ibb.co/Sw5GbY8S/image-2025-10-20-002311072.png" alt="image-2025-10-20-002311072" border="0"></a>

**COPY IT AND KEEP IT SOMEWHERE SAFE AS YOU WILL ONLY RECIEVE IT ONCE AND WILL USE IT ON VSCODE.**

## Final Phase: Initializing Git, Setting Username and Integrating on VsCode
Well done, If you've managed to make it far you're nearly there. Here are the final steps.

### Cloning Repository
1. Open **VSCode** 
2. Click **Extensions** and download **GitLab Workflow**  
<a href="https://ibb.co/HLjfqdr7"><img src="https://i.ibb.co/6ck7FB4Y/image-2025-10-20-003020617.png" alt="image-2025-10-20-003020617" border="0"></a>  
3. Click on the logo at the bottom of the page and then click on **Authenticate to GitLab Instance**  
<a href="https://ibb.co/d01tGC7W"><img src="https://i.ibb.co/gMHdzq6j/image-2025-10-20-003227429.png" alt="image-2025-10-20-003227429" border="0" width=200></a>     
4. Click on **Manually enter instance URL**  
5. Write our GitLab link which is `cseegit.essex.ac.uk`  
6. Click on **Enter an existing token** and paste the token I told you to copy and keep somewhere safe in the **Access Key** section  
7. Then click on **Source Control**  
<a href="https://imgbb.com/"><img src="https://i.ibb.co/cK0CPkgG/image-2025-10-20-004158244.png" alt="image-2025-10-20-004158244" border="0"></a>  
8. Click on **Clone Repository** and then **Clone from cseegit.essex.ac.uk** or **GitLab**. Go back to CSEE Gitlab and fetch the HTTPS. Then go back to VSCode and paste it unto the URL  
<a href="https://imgbb.com/"><img src="https://i.ibb.co/rGYsLH6X/image-2025-10-20-004445439.png" alt="image-2025-10-20-004445439" border="0" width=300></a>  
9. It should show you the repositories available click on `25-26 CE201-col / 25-26_CE201-col_team26` and then click the **HTTPS link**  
10. Select/Create a folder somewhere in your files and save the clone via **Select as Repository Destination**  
11. It will show a prompt which says: 
```
Would you like to open the cloned repository?
[Open]    [Open in New Window]    [Cancel]
```
Press **Open in a New Window**

Congratulations! You have just cloned all the files!

### Integration (Commit and Push)
Final Step. I don't want to waste anymore of your time. Keep going!

1. Try adding some files or make simple changes to existing ones and see if it works. If you notice **M** sign it means it's modified and ready for it to be pushed. 
2. To commit and push at the same time, Go to **Source Control** and then click on the drop down and press **Commit and Push** 
<a href="https://ibb.co/gb0VR8Mt"><img src="https://i.ibb.co/hxGfmNR2/image-2025-10-20-010027825.png" alt="image-2025-10-20-010027825" border="0"></a>  
3. It will open this prompt: 

```
There are no staged changes to your commit

Would you like to stage all your changes and commit them directly?
[Yes]            [Always]            [Never]             [Cancel]
```
Click Yes and YOU'RE DONE CONGRATULATIONS

Well almost...

### Issues you'll encounter amongst commit and push

#### Issue 
```
Make sure to configure your 'user.name' and 'user.email' in git.
[Open Git Log]        [Learn More]      [Cancel]
```

or
```
Not a git repository (or any of the parent directories): .git
```


**Issue 1** - You may have authenticated your account on GitLab but you havent authenticated your username or email on Git. Basically you gotta log in to Git for the changes to work.  
**Issue 2** - You haven't initialised the clone as the GitLab's Directory so whatever you type the system will not recognise it as one.   


Fortunately this is a simple fix!

1. Go to the terminal you can do this by clicking on **Terminal** section or using the shortcut ``Ctrl + '``
2. Then copy the path of the folder you used to clone your repository. You can do this on VSCode by: **Open Folder** >> Right click on the folder >> **Copy as Path**
3. Then write `cd` and paste the folder path e.g.: `cd "C:\Users\<name>\Downloads\<name of folder where you cloned your repository>"`   
4. Then write the command `git.init` to initialise
5. And finally write the command `git config --global user.name "<your essex username>"`   
e.g. For somebody name **Tom Brady** it should be written like this   
`git config --global user.name "tb27812"`

It should be working after that! If not set the email with the same format but this time use your full essex email. Here is the syntax

`git config --global user.email "<your essex email>"`   

### Completing Week 3 Task
1. Go to the `collaboration.txt` file and write the following format:   
`"Student XXX was here.  Date and time.  Merge conflicts encountered: none"`

Example:  
`Kelvin Quaye was here.  19/10/2025 22:34  Merge conflicts encountered: none`

2. Go to Tuleap >> **Backlog** and you should see the task `Familiarise with command-line cseegit
`
3. Click on the dropdown button below the task or the "v"
4. Find your name and task and set status to **Done**
    * It could be additionally useful if you can show screnshots of completing the task
That should be all for this week 

### Optional - Log your contributions in the Team Effort Log Weekly
* Go back to CSEE GitLab >> **MVP_Report**  >> **TeamEffortLog** and follow it's given format:
    * It would save you time from having to log everything last minute and end up forgetting certain things



