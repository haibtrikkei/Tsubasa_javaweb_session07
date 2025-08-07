package ra.edu.controller;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ra.edu.model.entity.Student;

@Controller
@RequestMapping(value = {"/","/student"})
public class StudentController {

    @GetMapping
    public String initInsertStudent(Model model){
        Student s = new Student();
        model.addAttribute("s",s);
        return "student/insertStudent";
    }

    @PostMapping
    public String insertStudent(@Valid @ModelAttribute Student s, BindingResult result, Model model){
        if(result.hasErrors()){
            //co loi
            model.addAttribute("s",s);
            return "student/insertStudent";
        }else{
            //goi den service de them du lieu Student vao database

            boolean bl = false;

            if(bl){
                return "";
            }else{
                //co loi khong insert duoc
                model.addAttribute("error","Insert failed!");
                model.addAttribute("s",s);
                return "student/insertStudent";
            }
        }
    }
}
