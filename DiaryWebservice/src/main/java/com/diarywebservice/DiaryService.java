package com.diarywebservice;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DiaryService {
	@Autowired
    private UserRepository userRepository;

    @Autowired
    private LoginRepository loginRepository;
    
    @Autowired
    private DiaryRepository diaryRepository;

    // user registration
    public void  registerUser(User user){
        userRepository.insertSignUp(user.getUsername(), user.getUserPhone(), user.getPassword());
    }

    // user login
    public int select_ID(String username, String password) {
        int regId = userRepository.selectRegId(username, password);
        loginRepository.insertLogin(regId);
        return regId;
    }

    // user logout
    public void logout_user(int regId){
    	System.out.println("REgId: " + regId);
        loginRepository.logoutUser(regId);
    }

    // password resetting
    public int selectUsername(String username, String password){
        int id = userRepository.selectUsername(username);
        if (id != 0){
            userRepository.updatePassword(password, id);
        }
        return id;
    }
    
    // inserting diary content
    public void insertDiary(Diary diary) {
    	diaryRepository.insertDiary(diary.getUsername(), diary.getTitle(), diary.getDescription());
    }
    
    // displaying diary list
    @Transactional
    public List<Diary> displayDiaryContents(String username1){
    	List<Object[]> contents = diaryRepository.displayDiary(username1);
    	List<Diary> diaryContents = new ArrayList<Diary>();
    	
    	for (Object[] diary : contents) {
			int diaryId = (int) diary[0];
			String username = (String) diary[1];
			String title = (String) diary[2];
			String description = (String) diary[3];
			String date_time = (String) diary[4];
		
			System.out.println("DiaryId: " + diaryId);
			System.out.println("username: " + username);
			System.out.println("title: " + title);
			System.out.println("description: " + description);
			System.out.println("date_time: " + date_time);
			
			diaryContents.add(new Diary(diaryId, username, title, description, date_time));
		}
    	return diaryContents;
    }
    
    // delete diary content
    public void deleteContent(int diaryId) {
    	diaryRepository.deleteDiary(diaryId);
    }
    
    //update diary content
    public void updateContent(Diary diary) {
    	diaryRepository.updateDiary(diary.getTitle(), diary.getDescription(), diary.getDiaryId());
    }
}
