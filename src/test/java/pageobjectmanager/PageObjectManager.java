package pageobjectmanager;

import pageobjectmodel.ResumeHeadLine;
import pageobjectmodel.LoginPage;
import pageobjectmodel.ProfileUpdatePage;
import pageobjectmodel.ResumeUpload;
import utility.FileReaderManager;

public class PageObjectManager {
    private static  ProfileUpdatePage profileUpdatePage;
    private static LoginPage loginpage;
private static FileReaderManager fileReader;
private static PageObjectManager pageObjectManager;
private static ResumeUpload resumeUpload;
private static ResumeHeadLine resumeHeadLine;

    public LoginPage getLoginpage() {
        if (loginpage == null) {
            loginpage = new LoginPage();
        }
        return loginpage;
    }

    public static ProfileUpdatePage getProfileUpdatePage() {
        if(profileUpdatePage==null){
            profileUpdatePage = new ProfileUpdatePage();
        }
        return profileUpdatePage;
    }

    public static FileReaderManager getFileReader() {
        if(fileReader==null){
            fileReader=new FileReaderManager();
        }
        return fileReader;
    }

    public static PageObjectManager getPageObjectManager() {
        if(profileUpdatePage==null){
            pageObjectManager=new PageObjectManager();
        }
        return pageObjectManager;
    }

    public static ResumeUpload getResumeUpload() {
        if(resumeUpload==null){
            resumeUpload=new ResumeUpload();
        }
        return resumeUpload;
    }

    public static ResumeHeadLine getKeySkillsPage() {
        if(resumeHeadLine==null){
            resumeHeadLine=new ResumeHeadLine();
        }
        return resumeHeadLine;
    }
}
