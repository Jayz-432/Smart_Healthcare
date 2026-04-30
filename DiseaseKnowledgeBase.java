package com.healthcare.service;

import com.healthcare.dto.DTOs.DiseaseResult;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

@Component
public class DiseaseKnowledgeBase {

    public static class Disease {
        public final String name;
        public final List<String> symptoms;
        public final List<String> requiredSymptoms;
        public final String description;
        public final List<String> precautions;
        public final List<String> recommendations;
        public final String severity;
        public final String specialist;
        public final boolean emergency;
        public final String bodySystem;

        public Disease(String name, List<String> symptoms, List<String> required,
                       String description, List<String> precautions, List<String> recommendations,
                       String severity, String specialist, boolean emergency, String bodySystem) {
            this.name = name; this.symptoms = symptoms; this.requiredSymptoms = required;
            this.description = description; this.precautions = precautions;
            this.recommendations = recommendations; this.severity = severity;
            this.specialist = specialist; this.emergency = emergency; this.bodySystem = bodySystem;
        }
    }

    private final List<Disease> diseases = new ArrayList<>();

    public DiseaseKnowledgeBase() { initializeDiseases(); }

    private void initializeDiseases() {

        // RESPIRATORY
        diseases.add(new Disease("Common Cold",
            Arrays.asList("runny nose","sneezing","sore throat","mild fever","cough","congestion","watery eyes","fatigue","mild headache"),
            Arrays.asList("runny nose","sneezing"),
            "A viral infection of the upper respiratory tract. Usually resolves within 7-10 days.",
            Arrays.asList("Rest adequately","Stay hydrated with warm fluids","Wash hands frequently","Avoid close contact","Use tissues properly"),
            Arrays.asList("Drink warm ginger-honey tea","Use saline nasal spray","Steam inhalation for congestion","Gargle with warm salt water","Over-the-counter decongestants if needed"),
            "LOW","General Physician",false,"Respiratory"));

        diseases.add(new Disease("Influenza (Flu)",
            Arrays.asList("high fever","severe body aches","chills","fatigue","headache","dry cough","sore throat","runny nose","vomiting","weakness"),
            Arrays.asList("high fever","body aches"),
            "A contagious respiratory illness caused by influenza viruses. More severe than the common cold.",
            Arrays.asList("Get annual flu vaccine","Avoid contact with infected persons","Wash hands regularly","Cover mouth when coughing","Rest at home"),
            Arrays.asList("Rest and drink plenty of fluids","Take fever-reducing medications","Antiviral drugs if prescribed early","Eat light nutritious food","Monitor temperature; seek care if fever exceeds 103F"),
            "MEDIUM","General Physician / Infectious Disease Specialist",false,"Respiratory"));

        diseases.add(new Disease("COVID-19",
            Arrays.asList("fever","dry cough","shortness of breath","loss of taste","loss of smell","fatigue","body aches","headache","sore throat","diarrhea","chills","confusion"),
            Arrays.asList("loss of taste","loss of smell","shortness of breath"),
            "An infectious disease caused by SARS-CoV-2. Ranges from mild symptoms to severe respiratory illness.",
            Arrays.asList("Isolate immediately","Wear N95 mask","Get vaccinated and boosted","Inform close contacts","Monitor oxygen levels"),
            Arrays.asList("Consult a physician immediately for testing","Rest and isolate for at least 5-10 days","Monitor oxygen saturation with pulse oximeter","Seek emergency care if breathing becomes difficult","Stay hydrated; take prescribed medications"),
            "HIGH","Infectious Disease Specialist / Pulmonologist",true,"Respiratory"));

        diseases.add(new Disease("Pneumonia",
            Arrays.asList("chest pain","cough with phlegm","fever","chills","difficulty breathing","fatigue","nausea","vomiting","diarrhea","confusion","rapid breathing"),
            Arrays.asList("chest pain","difficulty breathing","cough with phlegm"),
            "An infection that inflames the air sacs in one or both lungs, which may fill with fluid.",
            Arrays.asList("Get pneumococcal vaccine","Avoid smoking","Wash hands frequently","Treat respiratory infections early","Maintain good nutrition"),
            Arrays.asList("Seek immediate medical care","Take prescribed antibiotics/antivirals completely","Rest completely","Drink warm fluids","Use humidifier; monitor breathing"),
            "HIGH","Pulmonologist / Chest Physician",true,"Respiratory"));

        diseases.add(new Disease("Tuberculosis (TB)",
            Arrays.asList("persistent cough","coughing blood","chest pain","weight loss","fatigue","night sweats","fever","loss of appetite","shortness of breath","swollen lymph nodes"),
            Arrays.asList("persistent cough","night sweats","coughing blood"),
            "A serious bacterial infection caused by Mycobacterium tuberculosis, primarily affecting the lungs.",
            Arrays.asList("Complete full TB treatment course","Isolate during infectious phase","Use mask in public","Improve ventilation at home","Screen close contacts"),
            Arrays.asList("Get tested (sputum culture, chest X-ray)","Follow DOTS therapy under supervision","Never skip medication doses","Eat nutritious food to build immunity","Report to local health authorities"),
            "HIGH","Pulmonologist / TB Specialist",true,"Respiratory"));

        diseases.add(new Disease("Asthma",
            Arrays.asList("shortness of breath","wheezing","chest tightness","coughing at night","difficulty breathing during exercise","breathing difficulty"),
            Arrays.asList("wheezing","shortness of breath"),
            "A condition where airways narrow and swell, making breathing difficult.",
            Arrays.asList("Identify and avoid triggers","Keep rescue inhaler handy","Follow asthma action plan","Use air purifiers indoors","Avoid smoke and strong odors"),
            Arrays.asList("Take prescribed bronchodilator immediately","Use peak flow meter to monitor","Sit upright and stay calm during attack","Seek emergency care if inhaler doesn't help","Regular follow-up with pulmonologist"),
            "MEDIUM","Pulmonologist / Allergist",false,"Respiratory"));

        diseases.add(new Disease("Sinusitis",
            Arrays.asList("facial pain","nasal congestion","headache","thick nasal discharge","reduced sense of smell","cough","fever","toothache","ear pressure","fatigue","post-nasal drip"),
            Arrays.asList("facial pain","nasal congestion","thick nasal discharge"),
            "Inflammation of the sinuses, often caused by infection, allergy, or autoimmune conditions.",
            Arrays.asList("Rinse nasal passages with saline","Use humidifier","Avoid allergens and smoke","Stay hydrated","Treat allergies promptly"),
            Arrays.asList("Use saline nasal irrigation (neti pot)","Steam inhalation 2-3 times daily","Take prescribed decongestants/antibiotics","Apply warm compress to face","Consult ENT specialist if >10 days"),
            "LOW","ENT Specialist (Otolaryngologist)",false,"Respiratory"));

        // INFECTIOUS
        diseases.add(new Disease("Malaria",
            Arrays.asList("high fever","chills","shivering","sweating","headache","nausea","vomiting","muscle pain","fatigue","anemia"),
            Arrays.asList("chills","sweating"),
            "A life-threatening disease caused by Plasmodium parasites transmitted by infected mosquitoes.",
            Arrays.asList("Use mosquito repellents and nets","Take antimalarial prophylaxis if traveling","Eliminate standing water","Wear long-sleeved clothing","Drain stagnant water around home"),
            Arrays.asList("Seek immediate medical diagnosis (blood smear test)","Take prescribed antimalarial medications fully","Drink plenty of fluids","Rest adequately","Repeat blood test after treatment"),
            "HIGH","Infectious Disease Specialist",true,"Infectious"));

        diseases.add(new Disease("Dengue Fever",
            Arrays.asList("sudden high fever","severe headache","eye pain","joint pain","muscle pain","rash","mild bleeding","nausea","vomiting","fatigue"),
            Arrays.asList("sudden high fever","joint pain","rash"),
            "A mosquito-borne viral infection causing flu-like illness. Severe dengue can be life-threatening.",
            Arrays.asList("Prevent mosquito bites with repellents","Eliminate breeding sites","Use mosquito nets","Wear protective clothing","Stay in air-conditioned rooms"),
            Arrays.asList("Seek immediate medical attention","Monitor platelet count regularly","Stay well-hydrated; drink ORS","Avoid aspirin and ibuprofen","Watch for warning signs: severe abdominal pain, rapid breathing"),
            "HIGH","Infectious Disease Specialist",true,"Infectious"));

        diseases.add(new Disease("Typhoid Fever",
            Arrays.asList("sustained high fever","weakness","stomach pain","headache","loss of appetite","constipation","diarrhea","rash","sweating","confusion"),
            Arrays.asList("sustained high fever","stomach pain"),
            "A bacterial infection caused by Salmonella typhi, spread through contaminated food and water.",
            Arrays.asList("Drink only purified water","Eat well-cooked food","Maintain personal hygiene","Get typhoid vaccine","Avoid street food in endemic areas"),
            Arrays.asList("Get blood/stool culture test immediately","Take complete course of antibiotics","Rest and drink fluids","Eat bland, soft food","Follow up with doctor after antibiotic course"),
            "HIGH","Infectious Disease Specialist / Gastroenterologist",true,"Infectious"));

        diseases.add(new Disease("Chickenpox (Varicella)",
            Arrays.asList("itchy rash","blister-like sores","fever","fatigue","loss of appetite","headache","spots all over body","fluid-filled blisters","scabs"),
            Arrays.asList("itchy rash","blister-like sores","spots all over body"),
            "A highly contagious viral infection causing itchy rash and blister-like sores.",
            Arrays.asList("Isolate until all sores crust over","Get varicella vaccine","Avoid contact with immunocompromised","Keep nails short to prevent scratching","Wash bedding frequently"),
            Arrays.asList("Apply calamine lotion to reduce itching","Take antihistamines for itch relief","Keep skin clean and dry","Avoid scratching to prevent scarring","Antiviral medications if prescribed early"),
            "MEDIUM","Dermatologist / General Physician",false,"Infectious"));

        diseases.add(new Disease("Hepatitis / Liver Disease",
            Arrays.asList("jaundice","yellowing of skin","dark urine","fatigue","abdominal pain","nausea","vomiting","loss of appetite","pale stools","swollen abdomen","easy bruising"),
            Arrays.asList("jaundice","dark urine","yellowing of skin"),
            "Conditions that damage the liver including hepatitis, cirrhosis, and fatty liver disease.",
            Arrays.asList("Avoid alcohol completely","Get Hepatitis A and B vaccines","Practice safe hygiene","Avoid sharing needles","Maintain healthy weight"),
            Arrays.asList("Seek immediate medical attention","Get liver function tests and hepatitis panel","Avoid alcohol and hepatotoxic drugs","Follow prescribed antiviral/treatment regimen","Monitor with regular imaging"),
            "HIGH","Hepatologist / Gastroenterologist",true,"Digestive"));

        // CARDIOVASCULAR
        diseases.add(new Disease("Hypertension (High Blood Pressure)",
            Arrays.asList("severe headache","dizziness","blurred vision","nausea","shortness of breath","chest pain","nosebleeds","heart palpitations","fatigue"),
            Arrays.asList("severe headache","dizziness","blurred vision"),
            "A chronic condition where blood pressure in the arteries is persistently elevated.",
            Arrays.asList("Reduce salt intake","Exercise regularly","Maintain healthy weight","Limit alcohol","Manage stress","Quit smoking"),
            Arrays.asList("Monitor blood pressure regularly","Take antihypertensives as prescribed","Follow DASH diet","Reduce sodium intake","Seek emergency care for BP above 180/120"),
            "MEDIUM","Cardiologist / General Physician",false,"Cardiovascular"));

        diseases.add(new Disease("Heart Attack (Myocardial Infarction)",
            Arrays.asList("chest pain","chest pressure","chest tightness","pain radiating to left arm","pain radiating to jaw","shortness of breath","cold sweats","nausea","lightheadedness","sudden fatigue"),
            Arrays.asList("chest pain","chest pressure","pain radiating to left arm"),
            "Blockage of blood flow to the heart muscle. A life-threatening medical emergency.",
            Arrays.asList("CALL EMERGENCY SERVICES IMMEDIATELY","Do not drive yourself","Chew aspirin if not allergic (325mg)","Loosen tight clothing","Keep calm and sit or lie down"),
            Arrays.asList("CALL 112/911 IMMEDIATELY - THIS IS AN EMERGENCY","Do not delay seeking help","Chew and swallow one adult aspirin if available","Perform CPR if person becomes unresponsive","Every minute matters - time is muscle"),
            "CRITICAL","Cardiologist (Emergency)",true,"Cardiovascular"));

        // NEUROLOGICAL
        diseases.add(new Disease("Migraine",
            Arrays.asList("severe headache","throbbing pain on one side","nausea","vomiting","sensitivity to light","sensitivity to sound","aura","visual disturbances","fatigue","neck stiffness"),
            Arrays.asList("severe headache","sensitivity to light","nausea"),
            "Recurring moderate to severe headaches often accompanied by nausea and sensitivity to light/sound.",
            Arrays.asList("Identify and avoid triggers","Maintain regular sleep schedule","Manage stress","Stay hydrated","Limit caffeine and alcohol"),
            Arrays.asList("Take prescribed migraine medication at onset","Rest in a dark, quiet room","Apply cold/warm compress to head","Track migraine diary for triggers","Consult neurologist for preventive therapy"),
            "MEDIUM","Neurologist",false,"Neurological"));

        diseases.add(new Disease("Stroke",
            Arrays.asList("sudden numbness on one side","sudden confusion","difficulty speaking","sudden vision problems","severe headache","loss of balance","weakness on one side","facial drooping","arm weakness"),
            Arrays.asList("facial drooping","difficulty speaking","sudden numbness on one side"),
            "Interruption of blood supply to the brain. A medical emergency - FAST response is critical.",
            Arrays.asList("CALL EMERGENCY IMMEDIATELY","Note time symptoms started","Do not give food or water","Lie person on side if unconscious","Keep person calm"),
            Arrays.asList("CALL 112/911 IMMEDIATELY","Remember FAST: Face drooping, Arm weakness, Speech difficulty, Time to call","Get to hospital within 4.5 hours of symptoms","Do not give medications unless directed","Note exact time symptoms began"),
            "CRITICAL","Neurologist (Emergency)",true,"Neurological"));

        // METABOLIC
        diseases.add(new Disease("Diabetes Mellitus",
            Arrays.asList("frequent urination","excessive thirst","unexplained weight loss","extreme hunger","blurred vision","slow healing wounds","fatigue","tingling in hands and feet","frequent infections","dry mouth"),
            Arrays.asList("frequent urination","excessive thirst"),
            "A metabolic disease causing high blood sugar due to insulin deficiency or resistance.",
            Arrays.asList("Monitor blood glucose regularly","Follow diabetic diet","Exercise daily","Take medications as prescribed","Regular eye/foot checkups"),
            Arrays.asList("Get fasting blood sugar and HbA1c tests","Consult endocrinologist","Follow low-GI diet plan","Avoid sugary foods and beverages","Regular monitoring and medication compliance"),
            "MEDIUM","Endocrinologist / Diabetologist",false,"Metabolic"));

        diseases.add(new Disease("Hypothyroidism",
            Arrays.asList("fatigue","weight gain","cold intolerance","constipation","dry skin","hair loss","muscle weakness","slow heart rate","depression","memory problems","puffy face","hoarse voice"),
            Arrays.asList("fatigue","weight gain","cold intolerance","hair loss"),
            "A condition where the thyroid gland doesn't produce enough thyroid hormone.",
            Arrays.asList("Take prescribed thyroid hormone replacement","Regular thyroid function tests","Avoid excessive iodine","Be consistent with medication timing"),
            Arrays.asList("Get TSH, T3, T4 blood tests","Take levothyroxine as prescribed on empty stomach","Regular monitoring every 6-12 months","Eat selenium-rich foods (Brazil nuts, tuna)","Report symptoms changes to endocrinologist"),
            "MEDIUM","Endocrinologist",false,"Metabolic"));

        // DIGESTIVE
        diseases.add(new Disease("Gastroenteritis (Stomach Flu)",
            Arrays.asList("diarrhea","vomiting","nausea","stomach cramps","fever","dehydration","loss of appetite","muscle aches","headache"),
            Arrays.asList("diarrhea","vomiting","stomach cramps"),
            "Inflammation of the stomach and intestines, usually caused by viral or bacterial infection.",
            Arrays.asList("Wash hands before eating","Eat freshly cooked food","Drink clean water","Avoid sharing utensils","Maintain food hygiene"),
            Arrays.asList("Stay hydrated with ORS solution","Eat bland foods (BRAT diet)","Avoid dairy and fatty foods","Take prescribed anti-diarrheal if needed","Seek care if symptoms persist beyond 3 days"),
            "MEDIUM","Gastroenterologist / General Physician",false,"Digestive"));

        diseases.add(new Disease("Acid Reflux / GERD",
            Arrays.asList("heartburn","chest discomfort","regurgitation","difficulty swallowing","sour taste in mouth","chronic cough","hoarseness","bloating","nausea after eating"),
            Arrays.asList("heartburn","regurgitation"),
            "Chronic condition where stomach acid flows back into the esophagus causing irritation.",
            Arrays.asList("Eat smaller meals","Avoid lying down after eating","Avoid spicy and fatty foods","Quit smoking","Elevate head of bed"),
            Arrays.asList("Take antacids as prescribed","Avoid trigger foods (spicy, acidic, caffeine)","Maintain healthy weight","Don't eat 2-3 hours before bedtime","Consult gastroenterologist if persistent"),
            "LOW","Gastroenterologist",false,"Digestive"));

        diseases.add(new Disease("Appendicitis",
            Arrays.asList("severe abdominal pain","pain around navel moving to lower right","nausea","vomiting","fever","loss of appetite","abdominal bloating","diarrhea","rigidity of abdomen"),
            Arrays.asList("severe abdominal pain","pain in lower right abdomen"),
            "Inflammation of the appendix. A medical emergency requiring prompt surgical treatment.",
            Arrays.asList("Seek immediate emergency care","Do not take laxatives or enemas","Do not apply heat to abdomen","Avoid food and water until diagnosed"),
            Arrays.asList("GO TO EMERGENCY ROOM IMMEDIATELY","This is a medical emergency","Ultrasound or CT scan required for diagnosis","Surgical removal (appendectomy) usually needed","Do not take painkillers before diagnosis"),
            "CRITICAL","Emergency Surgeon",true,"Digestive"));

        diseases.add(new Disease("Food Poisoning",
            Arrays.asList("nausea","vomiting","diarrhea","stomach cramps","fever","weakness","dehydration","headache","muscle aches","blood in stool"),
            Arrays.asList("nausea","vomiting","diarrhea","stomach cramps"),
            "Illness caused by eating contaminated food containing bacteria, viruses, or toxins.",
            Arrays.asList("Eat freshly cooked food","Refrigerate leftovers promptly","Wash hands before food preparation","Check expiration dates"),
            Arrays.asList("Drink ORS to prevent dehydration","Eat bland foods when able (BRAT diet)","Avoid dairy and fatty foods","Seek care if vomiting blood or symptoms worsen"),
            "MEDIUM","Gastroenterologist / General Physician",false,"Digestive"));

        // URINARY
        diseases.add(new Disease("Urinary Tract Infection (UTI)",
            Arrays.asList("burning urination","frequent urination","cloudy urine","strong smelling urine","pelvic pain","lower back pain","blood in urine","fever","chills","fatigue"),
            Arrays.asList("burning urination","frequent urination"),
            "An infection in any part of the urinary system - kidneys, bladder, ureters, or urethra.",
            Arrays.asList("Stay well hydrated","Urinate frequently; don't hold","Wipe front to back","Avoid irritants like scented products","Wear cotton underwear"),
            Arrays.asList("Get urine culture test","Take full course of prescribed antibiotics","Drink 2-3 liters of water daily","Avoid caffeine and alcohol","Cranberry juice may help prevent recurrence"),
            "MEDIUM","Urologist / General Physician",false,"Urinary"));

        diseases.add(new Disease("Kidney Stones",
            Arrays.asList("severe flank pain","back pain below ribs","pain radiating to abdomen","pain during urination","blood in urine","nausea","vomiting","frequent urination","cloudy urine","fever and chills"),
            Arrays.asList("severe flank pain","blood in urine","pain during urination"),
            "Hard deposits of minerals and salts that form inside your kidneys.",
            Arrays.asList("Drink 2-3 liters of water daily","Reduce sodium intake","Limit animal protein","Avoid high-oxalate foods","Maintain healthy calcium intake"),
            Arrays.asList("Drink large amounts of water to pass small stones","Take prescribed pain relievers","Ultrasound/CT scan to diagnose","Surgical intervention for large stones","Follow-up with urologist"),
            "HIGH","Urologist / Nephrologist",true,"Urinary"));

        // MUSCULOSKELETAL
        diseases.add(new Disease("Arthritis",
            Arrays.asList("joint pain","joint stiffness","swelling in joints","reduced range of motion","warmth around joints","joint redness","fatigue","morning stiffness","difficulty walking","bone tenderness"),
            Arrays.asList("joint pain","joint stiffness","swelling in joints"),
            "Inflammation of one or more joints causing pain and stiffness that typically worsens with age.",
            Arrays.asList("Maintain healthy weight","Exercise regularly (low-impact)","Protect joints during activity","Apply hot/cold therapy","Avoid overexertion"),
            Arrays.asList("Consult rheumatologist for diagnosis","Take anti-inflammatory medications as prescribed","Physical therapy and range-of-motion exercises","Use joint supports or braces","Consider omega-3 supplementation"),
            "MEDIUM","Rheumatologist / Orthopedic Surgeon",false,"Musculoskeletal"));

        diseases.add(new Disease("Back Pain / Disc Herniation",
            Arrays.asList("back pain","lower back pain","pain radiating to legs","numbness in legs","tingling in legs","muscle spasms","difficulty bending","pain when sitting","stiffness","sciatica"),
            Arrays.asList("back pain","lower back pain"),
            "Pain in the back resulting from muscle strain, disc issues, or spinal conditions.",
            Arrays.asList("Maintain proper posture","Strengthen core muscles","Use ergonomic furniture","Lift objects with legs","Maintain healthy weight"),
            Arrays.asList("Apply ice first 48-72 hours then heat","Take prescribed pain relievers/muscle relaxants","Physical therapy exercises","Avoid prolonged bed rest","Consult orthopedic specialist for severe cases"),
            "LOW","Orthopedic Surgeon / Physiotherapist",false,"Musculoskeletal"));

        diseases.add(new Disease("Gout",
            Arrays.asList("sudden severe joint pain","joint swelling","redness in joint","warmth in joint","pain in big toe","joint tenderness","fever","tophi deposits","difficulty walking"),
            Arrays.asList("sudden severe joint pain","joint swelling","redness in joint"),
            "A form of arthritis characterized by sudden, severe attacks of pain in joints, often the big toe.",
            Arrays.asList("Limit alcohol consumption","Avoid high-purine foods (organ meats, shellfish)","Stay well hydrated","Maintain healthy weight","Monitor uric acid levels"),
            Arrays.asList("Take prescribed anti-inflammatory medications","Apply ice packs to affected joint","Rest and elevate affected area","Drink plenty of water","Get uric acid blood test; consult rheumatologist"),
            "MEDIUM","Rheumatologist",false,"Musculoskeletal"));

        // BLOOD
        diseases.add(new Disease("Anemia",
            Arrays.asList("extreme fatigue","weakness","pale skin","shortness of breath","dizziness","cold hands and feet","headache","irregular heartbeat","chest pain","brittle nails"),
            Arrays.asList("extreme fatigue","pale skin","shortness of breath"),
            "A condition where you lack enough red blood cells to carry adequate oxygen to your body's tissues.",
            Arrays.asList("Eat iron-rich foods","Take prescribed iron supplements","Include Vitamin C to enhance iron absorption","Treat underlying cause","Regular blood tests"),
            Arrays.asList("Get complete blood count (CBC) test","Take iron/vitamin B12 supplements as prescribed","Eat spinach, lentils, red meat, tofu","Pair iron foods with Vitamin C","Avoid tea/coffee with meals"),
            "MEDIUM","Hematologist / General Physician",false,"Blood"));

        // SKIN
        diseases.add(new Disease("Allergic Reaction",
            Arrays.asList("sneezing","runny nose","itchy eyes","skin rash","hives","swelling","itching","watery eyes","redness","nasal congestion","wheezing"),
            Arrays.asList("itchy eyes","skin rash","hives"),
            "An immune system response to a foreign substance. Can range from mild to severe (anaphylaxis).",
            Arrays.asList("Identify and avoid allergens","Carry antihistamines","Wear medical alert bracelet","Inform caregivers of allergies"),
            Arrays.asList("Take prescribed antihistamines","Apply hydrocortisone cream for skin reactions","Use nasal corticosteroid sprays","Seek emergency care for throat swelling","Consider allergy testing"),
            "LOW","Allergist / Immunologist",false,"Skin"));

        diseases.add(new Disease("Eczema (Atopic Dermatitis)",
            Arrays.asList("dry itchy skin","inflamed skin patches","red or brownish patches","small raised bumps","thickened cracked skin","raw swollen skin","itching at night","rash","skin flaking"),
            Arrays.asList("dry itchy skin","inflamed skin patches","rash"),
            "A condition that makes skin red, itchy, and inflamed. Tends to flare periodically.",
            Arrays.asList("Moisturize skin twice daily","Use mild unscented soaps","Avoid known triggers","Wear soft cotton fabrics","Keep nails short"),
            Arrays.asList("Apply prescribed topical corticosteroids","Use fragrance-free moisturizers liberally","Take antihistamines for itch relief","Avoid harsh chemicals","Consult dermatologist for severe cases"),
            "LOW","Dermatologist",false,"Skin"));

        diseases.add(new Disease("Conjunctivitis (Pink Eye)",
            Arrays.asList("red eyes","eye discharge","itchy eyes","burning sensation in eyes","swollen eyelids","crusty eyes in morning","light sensitivity","watery eyes","blurred vision"),
            Arrays.asList("red eyes","eye discharge","itchy eyes"),
            "Inflammation of the conjunctiva (outermost layer of the eye), commonly called pink eye.",
            Arrays.asList("Avoid touching eyes with hands","Don't share towels or eye makeup","Wash hands frequently","Dispose of contacts during infection","Avoid swimming pools"),
            Arrays.asList("Apply prescribed antibiotic/antiviral eye drops","Use warm compress for bacterial type","Cold compress for allergic type","Avoid contact lenses until healed","Consult ophthalmologist if worsening"),
            "LOW","Ophthalmologist",false,"Skin"));

        // MENTAL HEALTH
        diseases.add(new Disease("Depression",
            Arrays.asList("persistent sadness","loss of interest","fatigue","sleep changes","appetite changes","hopelessness","worthlessness","difficulty concentrating","social withdrawal","thoughts of self-harm"),
            Arrays.asList("persistent sadness","loss of interest","hopelessness"),
            "A mood disorder causing persistent sadness and loss of interest. Very treatable with professional help.",
            Arrays.asList("Seek professional mental health support","Maintain social connections","Follow regular routine","Limit alcohol","Exercise regularly"),
            Arrays.asList("Consult a psychiatrist or psychologist","Consider cognitive behavioral therapy (CBT)","Take prescribed antidepressants regularly","Build a support network","Practice mindfulness and self-care"),
            "MEDIUM","Psychiatrist / Psychologist",false,"Mental Health"));

        diseases.add(new Disease("Anxiety Disorder",
            Arrays.asList("excessive worry","restlessness","fatigue","difficulty concentrating","irritability","muscle tension","sleep problems","rapid heartbeat","sweating","trembling","panic attacks"),
            Arrays.asList("excessive worry","restlessness","panic attacks"),
            "A mental health condition characterized by persistent, excessive fear or worry.",
            Arrays.asList("Practice relaxation techniques","Limit caffeine intake","Exercise regularly","Get adequate sleep","Seek professional help"),
            Arrays.asList("Consult mental health professional","Practice deep breathing exercises","Consider therapy (CBT is highly effective)","Take prescribed medications","Mindfulness meditation and yoga can help"),
            "MEDIUM","Psychiatrist / Psychologist",false,"Mental Health"));

        // EMERGENCY
        diseases.add(new Disease("Heat Stroke",
            Arrays.asList("very high body temperature","hot dry skin","rapid breathing","confusion","unconsciousness","dizziness","nausea","headache","no sweating","rapid heart rate"),
            Arrays.asList("very high body temperature","hot dry skin","confusion"),
            "A life-threatening condition where body temperature rises dangerously high due to heat exposure.",
            Arrays.asList("Stay hydrated in hot weather","Avoid sun during peak hours","Wear light clothing","Take frequent breaks in shade","Never leave people in hot cars"),
            Arrays.asList("CALL EMERGENCY SERVICES","Move person to cool place immediately","Apply cool wet cloths or ice packs to neck, armpits, groin","Fan the person","Do not give fluids if unconscious"),
            "CRITICAL","Emergency Medicine",true,"Emergency"));
    }

    public List<Disease> getAllDiseases() { return diseases; }

    public List<DiseaseResult> predict(List<String> inputSymptoms) {
        List<String> normalizedInput = inputSymptoms.stream()
            .map(s -> s.toLowerCase().trim()).collect(Collectors.toList());

        List<DiseaseResult> results = new ArrayList<>();

        for (Disease disease : diseases) {
            List<String> matchedSymptoms = new ArrayList<>();
            for (String ds : disease.symptoms) {
                for (String us : normalizedInput) {
                    if (symptomMatches(ds, us) && !matchedSymptoms.contains(ds)) {
                        matchedSymptoms.add(ds); break;
                    }
                }
            }
            if (matchedSymptoms.isEmpty()) continue;

            boolean hasRequired = disease.requiredSymptoms.stream()
                .anyMatch(req -> matchedSymptoms.stream().anyMatch(m -> symptomMatches(req, m) || symptomMatches(m, req)));

            if (!hasRequired && matchedSymptoms.size() < 2) continue;

            double confidence = Math.min(95.0,
                (matchedSymptoms.size() * 100.0 / disease.symptoms.size()) + (hasRequired ? 20.0 : 0.0));

            DiseaseResult result = new DiseaseResult();
            result.setDiseaseName(disease.name);
            result.setMatchScore(matchedSymptoms.size());
            result.setConfidence(Math.round(confidence * 10.0) / 10.0);
            result.setDescription(disease.description);
            result.setMatchedSymptoms(matchedSymptoms);
            result.setPrecautions(disease.precautions);
            result.setRecommendations(disease.recommendations);
            result.setSeverityLevel(disease.severity);
            result.setSpecialistToVisit(disease.specialist);
            result.setEmergencyWarning(disease.emergency);
            result.setBodySystem(disease.bodySystem);
            results.add(result);
        }

        results.sort((a, b) -> {
            if (a.isEmergencyWarning() != b.isEmergencyWarning()) return a.isEmergencyWarning() ? -1 : 1;
            if (b.getMatchScore() != a.getMatchScore()) return Integer.compare(b.getMatchScore(), a.getMatchScore());
            return Double.compare(b.getConfidence(), a.getConfidence());
        });

        return results.stream().limit(5).collect(Collectors.toList());
    }

    private boolean symptomMatches(String a, String b) {
        String na = a.toLowerCase().trim(), nb = b.toLowerCase().trim();
        if (na.equals(nb) || na.contains(nb) || nb.contains(na)) return true;
        String[] wa = na.split("\\s+"), wb = nb.split("\\s+");
        int matched = 0;
        for (String x : wa) { if (x.length() <= 2) continue;
            for (String y : wb) { if (y.length() <= 2) continue;
                if (x.equals(y) || x.contains(y) || y.contains(x)) matched++; } }
        return matched >= 1 && (wa.length <= 2 || matched >= wa.length / 2);
    }
}
