package com.diarywebservice;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class DiaryController {
	@Autowired
    private DiaryService diaryService;

    @PostMapping("/register")
    public ResponseEntity<Void> registerUser( @RequestBody User user){
        diaryService.registerUser(user);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody LoginRequest loginRequest) {
            int regId = diaryService.select_ID(loginRequest.getUsername(), loginRequest.getPassword());
            if (regId != 0) {
                return new ResponseEntity<>(new LoginResponse(regId), HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Invalid Credential", HttpStatus.UNAUTHORIZED);
            }
    }

    @PutMapping("/logout")
    public ResponseEntity<Void> logoutUser(@RequestBody LoginUser loginUser){
        diaryService.logout_user(loginUser.getRegId());
        System.out.println("REgId: " + loginUser.getRegId());
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PostMapping("/updatePassword")
    public ResponseEntity<?> updatePassword(@RequestBody UpdatePassword updatePassword){
        int id = diaryService.selectUsername(updatePassword.getUsername(), updatePassword.getPassword());
        return new ResponseEntity<>(new LoginResponse(id), HttpStatus.OK);
    }
    
    @PostMapping("/insertDiary")
    public ResponseEntity<Void> insertDiaryContents(@RequestBody Diary diary){
    	diaryService.insertDiary(diary);
    	return new ResponseEntity<Void>(HttpStatus.CREATED);
    }
    
    @GetMapping("/displayList")
    public ResponseEntity<List<Diary>> displayDiaryContents(@RequestParam("username") String username){
    	List<Diary> contents = diaryService.displayDiaryContents(username);
    	return new ResponseEntity<List<Diary>>(contents, HttpStatus.OK);
    }
    
    @PostMapping("/deleteContent")
    public ResponseEntity<Void> deleteDiaryContent(@RequestParam("diaryId") int diaryId){
    	diaryService.deleteContent(diaryId);
    	return new ResponseEntity<Void>(HttpStatus.OK);
    }
    
    @PutMapping("/updateContent")
    public ResponseEntity<Void> updateDiaryContent(@RequestBody Diary diary){
    	diaryService.updateContent(diary);
    	return new ResponseEntity<Void> (HttpStatus.OK);
    }
}
