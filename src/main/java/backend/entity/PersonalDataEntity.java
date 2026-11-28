package backend.entity;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;

import lombok.*;

/**
 *
 * @author mohamad
 */

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class PersonalDataEntity {
    
   @Id 
   @GeneratedValue(strategy=GenerationType.AUTO)
   private Long id;

   // Nome da criança
   @NotBlank(message = "Child's may not be empty or null")
   private String childsName;

   // Data de nascimento
   @NotBlank(message = "Date of birth may not be empty or null")
   private String dateBirth;

   // Nome dos pais
   @NotBlank(message = "Parent's may not be empty or null")
   private String parentsName;

   // Com quem mora?
   @NotBlank(message = "With whom you live may not be empty or null")
   private String withWhomLive;

   // Escola
   @NotBlank(message = "School may not be empty or null")
   private String school;

   // Queixas da família
   @NotBlank(message = "Family complaints may not be empty or null")
   private String familyComplaints;
   
   private boolean active = true;

   //@JsonIgnore
   @OneToOne(mappedBy = "personalDataPregnancyBirth")
   private PregnancyBirthEntity pregnancyBirth;

   //@JsonIgnore
   @OneToOne(mappedBy = "personalDataMedicalHistory")
   private MedicalHistoryEntity medicalHistory;

   //@JsonIgnore
   @OneToOne(mappedBy = "personalDataDevelopmentData")
   private DevelopmentDataEntity developmentData;

   //@JsonIgnore
   @OneToOne(mappedBy = "personalDataFood")
   private FoodEntity food;

   //@JsonIgnore
   @OneToOne(mappedBy = "personalDataUnfurl")
   private UnfurlEntity unfurl;

    //@JsonIgnore
    @OneToOne(mappedBy = "personalDataPlay")
    private PlayEntity play;

   //@JsonIgnore
   @OneToOne(mappedBy = "personalDataDailyLivingActivities")
   private DailyLivingActivitiesEntity dailyLivingActivities;
}


