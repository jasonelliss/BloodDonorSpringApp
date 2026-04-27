package com.jason.blooddonor;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller  // designate this as a controller
public class BloodDonorController {

    @GetMapping  // create mapping for home page
    public String showDonorForm(Model model) {
        model.addAttribute("donor", new Donor());  // create an empty donor object
        return "donor_form";  // mustache template
    }

    @PostMapping("/submitDonorForm")  // when this form is submitted a donor object is created
    public String processDonorForm(@Valid Donor donor, BindingResult bindingResult, Model model) {  // and we are going to call the processDonorForm method
        // binding result is going to have info about validation errors
        if (bindingResult.hasFieldErrors()) {
            List<FieldError> fieldErrors = bindingResult.getFieldErrors();  // get field errors and store them in a list
            Map<String, String> validationErrorMap = ErrorUtils.createErrorMap(fieldErrors);  // create error map using the fieldErrors list
            model.addAttribute("validationErrorMap", validationErrorMap);  // add the attribute
            return "donor_form";  // if there are errors, display them on the page
        }

        else {  // no errors
            String resultMessage;  // create a String variable for the result message
            List<String> ineligibileReasons = new ArrayList<>();  // create a new ArrayList for ineligibility reason

            if (donor.getAge() < 16) {
                ineligibileReasons.add("Age must be at least 16");
            }

            if (donor.getWeight() < 110) {
                ineligibileReasons.add("Weight must be at least 110lbs");
            }

            // check the length of the list to determine eligibility - if there are items on the list they are ineligible
            if (ineligibileReasons.isEmpty()) {  // if the list is empty
                resultMessage = "You may be eligible to donate blood";  // let the user know they are eligible
            } else {  // otherwise
                resultMessage = "You are NOT eligible to donate blood";  // let them know they are ineligible
                model.addAttribute("ineligibleReasons", ineligibileReasons);  // only add if donor is not eligible
            }

            model.addAttribute("resultMessage", resultMessage);  // create result object
            return "results";  // this will return the results.mustache template
        }
    }
}
