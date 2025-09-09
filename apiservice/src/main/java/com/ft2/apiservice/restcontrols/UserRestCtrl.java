package com.ft2.apiservice.restcontrols;

import java.util.HashMap;
import java.util.Map;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ft2.apiservice.models.ResetPasswordModel;
import com.ft2.apiservice.models.UserModel;
import com.ft2.apiservice.repository.UserRepo;

@RestController
@RequestMapping("/api/user")
@CrossOrigin("*")
public class UserRestCtrl {

    @Autowired
    UserRepo repo;

    // @PostMapping("/Login")
    // public Map<String, Object> getlogin(@RequestBody UserModel d) {
    // Map<String, Object> loginResult = repo.getlogin(d.getEmail(),
    // d.getPassword());

    // return loginResult;
    // }

    @PostMapping("/register")
    public Map<String, Object> addRegister(@RequestBody UserModel d) {
        Map<String, Object> result = new HashMap<>();
        // error unique
        try {
            repo.addRegister(d.getEmail(), d.getPassword());
            result.put("result", "Add password Success");
        } catch (Exception e) {
            result.put("result", "Password tidak boleh kosong : " + e);
            return result;
        }
        return result;
    }

    @PostMapping("/getpassword")
    public ResponseEntity<Map<String, Object>> validatePassword(@RequestBody UserModel d) {
        Map<String, Object> result = new HashMap<>();
        Map<String, Object> existingUsers;

        // Cek apakah password sudah ada di basis data
        existingUsers = repo.finebyPassword(d.getPassword());
        if (!existingUsers.isEmpty()) {
            // result.put("result", existingUsers);
            result.put("result", "Password Sudah Terpakai");
            return new ResponseEntity<>(result, HttpStatus.OK);
        }
        result.put("result", d.getPassword());
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PostMapping("/getemail")
    public ResponseEntity<Map<String, Object>> validateEmail(@RequestBody UserModel d) {
        Map<String, Object> result = new HashMap<>();
        Map<String, Object> existingUsers;

        // Cek apakah email sudah ada di basis data
        existingUsers = repo.findByEmail(d.getEmail());
        Boolean cekisdelet = d.isDelete();
        if (!existingUsers.isEmpty()) {
            // result.put("result", existingUsers);
            result.put("result", "Email Sudah Terpakai");
            return new ResponseEntity<>(result, HttpStatus.OK);
        } else if (cekisdelet == true) {
            result.put("result", "Email Sudah Terhapus");
            return new ResponseEntity<>(result, HttpStatus.OK);
        }
        result.put("result", d.getEmail());
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PostMapping("/getemail2")
    public ResponseEntity<Object> validateEmailLupaPass(@RequestBody UserModel d) {
        Map<String, Object> result = repo.findByEmail2(d.getEmail());
        if (result != null && !result.isEmpty()) {
            // result.put("result", d.getEmail());
            // System.out.println(result);
            return ResponseEntity.status(HttpStatus.OK).body(result);
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Email Tidak Terdaftar");
        }
    }

    // Insert pass lama ke table reset password
    @PostMapping("/insert")
    public void addoldpas(@RequestBody ResetPasswordModel d) {
        repo.addoldpass( d.getOldPassword());
    }

    // untuk mencari id ke berapa dari table reset password
    @GetMapping("/resetpassword/getid")
    public Long getidResetPass() {
        return repo.getidResetPass();
    }
    
    @PostMapping("/newpass/{id}")
    public void addnewpass(@PathVariable long id, @RequestBody ResetPasswordModel d){
        repo.addnewpass(d.getNewPassword(), id,id);
    }

    @PostMapping("/login")
    public ResponseEntity<Object> getLogin(@RequestBody UserModel userModel) {
        // Cek apakah data login ditemukan
        Map<String, Object> loginResult = repo.getlogin(userModel.getEmail(), userModel.getPassword());

        // Jika data tidak ditemukan
        if (loginResult == null || loginResult.isEmpty()) {
            // Data tidak ditemukan, tambahkan login attempt
            repo.updateLoginAttempt(userModel.getEmail());
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("Email or password is incorrect");
        } else {
            // Periksa apakah kolom is_delete ada dalam loginResult
            if (loginResult.containsKey("is_delete")) {
                // Ambil nilai dari is_delete, Menghindari NullPointerException :
                boolean isUserDelete = loginResult.get("is_delete") != null ? (boolean) loginResult.get("is_delete")
                        : false;

                if (isUserDelete) {
                    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                            .body("Akun Sudah Terhapus");
                }
            }
            // Data ditemukan, kembalikan loginResult
            return ResponseEntity.status(HttpStatus.OK).body(loginResult);
        }
    }

    // Lock user jika login attem >= 3
    @PutMapping("/lockUser")
    public Map<String, Object> lockUser(@RequestBody Map<String, String> request) {
        Map<String, Object> response = new HashMap<>();
        String email = request.get("email");
        String password = request.get("password");

        try {
            repo.updateLockStatus(email, password);
            response.put("status", "success");
            response.put("message", "User locked successfully");
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "An error occurred: " + e.getMessage());
        }

        return response;
    }

    @GetMapping("/byid/{id}")
    public UserModel getuserById(@PathVariable long id) {
        return repo.getuserById(id);
    }

    @PutMapping("/edt/{id}")
    public Map<String, Object> edt(@Valid @PathVariable long id, @RequestBody UserModel d) {
        Map<String, Object> result = new HashMap<>();
        try {
            repo.edtUser(d.getEmail(), d.getPassword(), id);
            result.put("result", "edit success");
            return result;
        } catch (DataIntegrityViolationException e) {
            result.put("result", "Data tidak boleh kembar :" + e);
            return result;
        }
    }

    @PutMapping("/daftar")
    public Map<String, Object> daftar(@RequestBody UserModel d) {
        Map<String, Object> result = new HashMap<>();

        return result;
    }

    // Untuk update password pada Lupa Password
    // @PutMapping("/editPassword/{userId}")
    // public ResponseEntity<String> editPassword(@PathVariable Long userId,
    // @RequestBody UserModel request) {
    // repo.editPass(request.getPassword(), userId);

    // return ResponseEntity.ok("Password updated successfully");
    // }

    // Lupas Password
    @PutMapping("/editPassword/{userId}")
    public ResponseEntity<String> editPassword(@PathVariable Long userId, @RequestBody UserModel request) {
        String password = request.getPassword();

        if (password.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Password tidak boleh kosong");
        } else if (password.length() < 8) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Password tidak boleh kurang dari 8 karakter");
        } else {
            Long modifiedBy = userId;
            repo.editPass(password, userId, modifiedBy);
            return ResponseEntity.ok("Password berhasil diperbarui");
        }
    }
}
