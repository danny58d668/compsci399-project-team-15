# Project Team 15
**StudyPal**

StudyPal is a mobile application that allows valid Auckland University students to find a study partner to study with.

## Features
Once inside the app, users can:
- Add a study post with details such as course name, description, and location, which will be added to the post pool along with other posts.
- Delete their own posts.
- Search for posts made by other users.

## Prerequisites
To install and run the software, you will need:
- [Android Studio](https://developer.android.com/studio) (latest version)
- [Java JDK 11](https://www.oracle.com/java/technologies/downloads/)
- Android SDK

## Installation
Follow these steps to set up the development environment:
1. Download and install the latest version of Android Studio.
2. Download and install Java JDK 11.
3. Install the Android SDK.

## Project Management tool
 - [Jira](https://studypal-399.atlassian.net/jira/software/projects/STUD/boards/1/roadmap)

## Running the App
To run the app in Android Studio, follow these steps:
1. Clone the project repository:
   ```
   git clone https://github.com/uoa-compsci399-s1-2023/project-team-15.git
   ```
2. Open the project in Android Studio.
3. Click the build hammer icon to build the project. 

    ![image](https://github.com/uoa-compsci399-s1-2023/project-team-15/assets/64885313/3cb40ce5-b9cc-4897-885e-b64da8c3d253)
4. Define a valid SDK location with an ANDROID_HOME environment variable or by setting the sdk.dir path in your project's local properties file. (Choose any directory as you wish)
   - Click Graddle script on your left side of the project and go to local properties and change the directory.
5. Click the build hammer again wait for the build to finish.
6 Click on Add Configuration.

   ![image](https://github.com/uoa-compsci399-s1-2023/project-team-15/assets/64885313/9117eed2-6cc7-40a1-9845-9dd7786fb4c8)
7. Click add new and click android app.
8. Change the module and click ok.

   ![image](https://github.com/uoa-compsci399-s1-2023/project-team-15/assets/64885313/98a778da-8bed-4afd-952d-b09ecd141cd1)
9. Click on drowpmenu to open device manager(your will show device manager)

   ![image](https://github.com/uoa-compsci399-s1-2023/project-team-15/assets/64885313/954e8526-d0b3-4ca1-995f-526d3ffa02be)
10. Under Virtual, click create device.
   - Choose any device and click next
   - select a system image where choose a release name (e.g., Nougat) and API level 24.
   - click the download button after Nougat.
   
   ![image](https://github.com/uoa-compsci399-s1-2023/project-team-15/assets/64885313/65284dc3-21c5-4ec1-9590-516cb65981b3)
   - Once the download has finsihed click the finish button.
   - CLick next and click finsih.
11. Run the project on the emulator by clicking the green play button.
   
    ![image](https://github.com/uoa-compsci399-s1-2023/project-team-15/assets/64885313/68ab42e6-226e-4675-ae92-e890fec6ffea)   
12. Open the Gradle menu:
   On the right side of the Android Studio interface, you'll see a tab named Gradle. Click on it to open the Gradle menu.

13. Run signingReport:
   In the Gradle menu, you'll see a tree of tasks. Navigate to your-app-module -> Tasks -> android -> signingReport. Double click on signingReport. This will run the Gradle task that will generate the SHA-1 fingerprint for your debug key.

14. View the output:
   After running signingReport, you'll see an output in the 'Run' tab at the bottom of Android Studio. This output includes the SHA-1 fingerprint for your debug key.

15. Update database
    - Run the app first, then go to device file exploer, data>user>0> com.example.myapplication > databases
    - Upload database from src/main/java/com/example/myapplication/StudyPal.db, relaunch the app to connect with the correct database
  
## Built With
- Android Studio - The IDE used
- Gradle - Dependency Management

## Technology used
- back end - java
- Front end - java and xml
- database - SQLite 

## Future Plans
- Build a chat system on this application, so user can privately discuss and share thier personal details to each other.

## Authors
See the list of [contributors](https://github.com/uoa-compsci399-s1-2023/project-team-15/contributors) who participated in this project.

## Acknowledgments
- Learn about recyclerView https://www.youtube.com/watch?v=Mc0XT58A1Z4
- Learn animantion of the screen https://www.youtube.com/watch?v=f7LFSFatQ1E&list=PLbKub4Jss9oWpmtxAPJ_q9Y_W89D6GeYs&index=6
