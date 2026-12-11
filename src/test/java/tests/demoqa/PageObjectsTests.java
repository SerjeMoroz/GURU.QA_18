package tests.demoqa;

import examples.BaseTest;
import examples.userData;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import pages.RegistrationPage;
import pages.components.RegistrationResultModal;

import static examples.Faker.*;
import static io.qameta.allure.Allure.step;
import static java.lang.Thread.sleep;


public class PageObjectsTests extends BaseTest {

    RegistrationPage registrationPage = new RegistrationPage();
    RegistrationResultModal registrationResultModal = new RegistrationResultModal();
    userData user = new userData();

    @DisplayName("Проверка регистрации разных гендеров")
//    @CsvSource(value = {
//            "Male",
//            "Female",
//            "Other"
//    })

    @Tag("Smoke")
    @CsvFileSource (resources = "/testdata/fileNameGender.csv")
    @ParameterizedTest(name = "гендер: {0} и хобби:{1}")

    void successfulRegistration(String gender, String hobby) {
        step("Заполняется форма", () -> {
            registrationPage.openPage();
            registrationPage.setUserInformation(user.getFirstName(), user.getLastName(), user.getEmail(), user.getPhone());
            registrationPage.setBirthDate(user.getBirtDay(), user.getBirtMonth(), user.getBirtYear());
            registrationPage.setGenderAndHobbie(gender, hobby);
            registrationPage.setSubjectAndUploadPicture(user.getSubject());
            registrationPage.setAddress(user.getCurrAddress(), user.getState(), user.getCity());
            registrationPage.submitForm();
        });
        step("Сверка результатов в модальном окне", () -> {
            registrationPage.registrationResultModalAppears();
            registrationPage.verifyModalWindowResult("Student name", user.getFirstName() + user.getLastName());
            registrationPage.verifyModalWindowResult("Student Email", user.getEmail());
            registrationPage.verifyModalWindowResult("Gender", gender);
            registrationPage.verifyModalWindowResult("Mobile",  user.getPhone());
            registrationPage.verifyModalWindowResult("Date of birth", user.getBirtDay() + user.getBirtMonth() + user.getBirtYear());
            registrationPage.verifyModalWindowResult("Subjects", user.getSubject());
            registrationPage.verifyModalWindowResult("Hobbies", hobby);
            registrationPage.verifyModalWindowResult("Picture", "BlueBird.jpg");
            registrationPage.verifyModalWindowResult("State and City", user.getState() + user.getCity());
            registrationResultModal.closeModalWindow();
        });
    }

}
