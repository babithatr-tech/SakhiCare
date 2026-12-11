package com.womenshealth.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Map;

@Controller
public class HealthContentController {

    private final Map<String, Map<String, Object>> topics = Map.of(

        "menstrual-health", Map.of(
            "title", "Menstrual Health",
            "subtitle", "Understand your menstrual cycle and learn how to care for your body during every stage.",
            "intro", "Menstruation is a natural biological process. It occurs when the lining of the uterus is shed through the vagina because pregnancy has not occurred. Menstrual health includes understanding your cycle, managing symptoms, maintaining hygiene and receiving appropriate healthcare.",
            "sections", List.of(
                Map.of(
                    "heading", "1. Understanding the Menstrual Cycle",
                    "content", "The menstrual cycle is counted from the first day of one period to the first day of the next. It involves hormonal changes that prepare the body for a possible pregnancy. The cycle includes menstruation, the follicular phase, ovulation and the luteal phase. A typical adult cycle often falls between 21 and 35 days, although individual cycles can vary."
                ),
                Map.of(
                    "heading", "2. The Four Stages of the Cycle",
                    "content", "Menstruation: The uterine lining is shed and leaves the body as menstrual blood. Follicular phase: Hormones stimulate the development of an egg and the uterine lining begins to build up. Ovulation: An ovary releases an egg. Luteal phase: Hormones prepare the uterine lining; if pregnancy does not occur, hormone levels fall and another period begins."
                ),
                Map.of(
                    "heading", "3. Common Period Symptoms",
                    "content", "Some people experience cramps, lower-back pain, bloating, breast tenderness, headaches, tiredness or mood changes before or during their periods. Symptoms differ from person to person and may change over time. Tracking dates, flow and symptoms can help you understand your own pattern."
                ),
                Map.of(
                    "heading", "4. Managing Period Pain",
                    "content", "A warm bath, a heat pad or a hot-water bottle wrapped in a towel may help ease cramps. Gentle movement such as walking, yoga or swimming may also help. Ask a qualified healthcare professional or pharmacist about suitable pain relief, especially if you have other health conditions or take other medicines."
                ),
                Map.of(
                    "heading", "5. Menstrual Hygiene",
                    "content", "Choose menstrual products that are safe, comfortable and suitable for you, such as sanitary pads, tampons, menstrual cups or reusable products. Follow the product instructions and change or clean them as recommended. Wash your hands before and after changing products. Reusable cloth products should be washed thoroughly and dried completely before reuse. Dispose of used disposable products in a bin; do not flush them."
                ),
                Map.of(
                    "heading", "6. Menstrual Myths and Facts",
                    "content", "Menstruation is not an illness and menstrual blood does not make a person impure. People can generally continue their normal activities, including studying, exercising and socialising, according to their comfort. Menstrual cycles are not identical for everyone, and variation does not automatically mean something is wrong."
                ),
                Map.of(
                    "heading", "7. When Should You Seek Medical Advice?",
                    "content", "Seek medical advice if your periods become unusually heavy, painful or irregular; if pain interferes with daily activities; if you bleed between periods; or if you are worried about a sudden change. Severe or worsening pelvic pain deserves prompt assessment. Do not ignore symptoms that affect your everyday life."
                )
            ),
            "tips", List.of(
                "Keep a calendar or period-tracking diary.",
                "Carry an extra menstrual product when travelling.",
                "Eat balanced meals, stay hydrated and get enough rest.",
                "Ask for medical help when symptoms are severe or unusual."
            ),
            "sources", List.of(
                Map.of("name", "WHO - Menstrual Health", "url", "https://www.who.int/news-room/fact-sheets/detail/menstrual-health"),
                Map.of("name", "NHS - Period Pain", "url", "https://www.nhs.uk/symptoms/period-pain/"),
                Map.of("name", "Government of India - Menstrual Protection", "url", "https://www.mohfw.gov.in/")
            )
        ),

        "personal-hygiene", Map.of(
            "title", "Personal Hygiene",
            "subtitle", "Simple daily habits that support cleanliness, comfort and general well-being.",
            "intro", "Personal hygiene means caring for your body and keeping it clean. Good hygiene practices help reduce the spread of germs, support skin health and make everyday life more comfortable.",
            "sections", List.of(
                Map.of(
                    "heading", "1. Hand Hygiene",
                    "content", "Wash your hands with soap and clean water before eating or preparing food, after using the toilet, after coughing or sneezing, and whenever they are visibly dirty. Rub all parts of your hands, including palms, backs, between fingers and under nails, for at least 20 seconds. Rinse and dry them properly."
                ),
                Map.of(
                    "heading", "2. Bathing and Body Care",
                    "content", "Bathe regularly according to your activity, climate and personal needs. Clean areas where sweat and dirt collect, such as underarms, feet and skin folds. Dry your body gently, especially between skin folds, and wear clean clothes. Avoid harsh scrubbing that irritates the skin."
                ),
                Map.of(
                    "heading", "3. Intimate Hygiene",
                    "content", "Clean the external genital area gently with water. The vagina is self-cleaning; internal washing or douching is not needed. Avoid perfumed sprays, harsh soaps and scented products that may cause irritation. Wear breathable, comfortable underwear and change it regularly."
                ),
                Map.of(
                    "heading", "4. Menstrual Hygiene",
                    "content", "Wash your hands before and after changing menstrual products. Change disposable products according to their instructions and your flow. Wash reusable products as directed and allow them to dry completely. Store clean products in a dry, clean place."
                ),
                Map.of(
                    "heading", "5. Skin and Hair Care",
                    "content", "Use gentle products that suit your skin and hair. Avoid sharing personal items such as combs, razors, towels and makeup. Clean makeup tools regularly. Protect your skin from excessive sun exposure and seek advice if you notice a persistent rash, infection or unusual skin change."
                ),
                Map.of(
                    "heading", "6. Oral Hygiene",
                    "content", "Brush your teeth twice a day with fluoride toothpaste and clean between your teeth regularly. Limit frequent sugary snacks and drinks. Regular dental check-ups can help identify problems early. Do not ignore persistent tooth pain or bleeding gums."
                ),
                Map.of(
                    "heading", "7. Preventing Common Infections",
                    "content", "Handwashing, clean clothing, safe food handling and not sharing personal items can reduce the spread of some infections. Seek medical advice for persistent itching, unusual discharge, unpleasant odour, sores, pain or burning during urination. Avoid self-medicating or using harsh home remedies."
                )
            ),
            "tips", List.of(
                "Wash your hands with soap for at least 20 seconds.",
                "Use clean towels and change damp clothing.",
                "Avoid scented products on sensitive intimate areas.",
                "Never share personal hygiene items."
            ),
            "sources", List.of(
                Map.of("name", "CDC - Hand Hygiene FAQs", "url", "https://www.cdc.gov/clean-hands/faq/"),
                Map.of("name", "CDC - Personal Hygiene Guidance", "url", "https://www.cdc.gov/water-emergency/safety/guidelines-for-personal-hygiene-during-an-emergency.html")
            )
        ),

        "nutrition", Map.of(
            "title", "Nutrition",
            "subtitle", "Learn how balanced eating supports energy, growth and women's health.",
            "intro", "Good nutrition provides the energy and nutrients needed for the body to function. A healthy diet includes variety, balance, moderation and adequate amounts of nutritious foods. Food needs differ according to age, activity, health and stage of life.",
            "sections", List.of(
                Map.of(
                    "heading", "1. Understanding a Balanced Diet",
                    "content", "A balanced diet includes a variety of whole grains, pulses, fruits, vegetables, nuts, seeds, protein-rich foods and suitable sources of healthy fats. Rice, ragi, jowar, wheat, dal, beans, vegetables, fruits, curd and nuts can all contribute to a varied diet. No single food provides every nutrient."
                ),
                Map.of(
                    "heading", "2. Iron and Anaemia",
                    "content", "Iron is needed to make haemoglobin, which carries oxygen in the blood. Iron deficiency can contribute to anaemia. Menstruating people may be at increased risk because of blood loss. Vegetarian sources include lentils, beans, chickpeas, leafy vegetables, seeds and iron-fortified foods. Pair plant sources of iron with vitamin C foods such as lemon, amla, guava or oranges to improve absorption."
                ),
                Map.of(
                    "heading", "3. Calcium and Bone Health",
                    "content", "Calcium supports bones and teeth and helps muscles and nerves function. Sources include milk, curd, paneer, calcium-fortified foods, ragi and some leafy vegetables. Vitamin D also helps the body absorb calcium. Ask a healthcare professional if you are concerned about your calcium or vitamin D intake."
                ),
                Map.of(
                    "heading", "4. Protein for Growth and Repair",
                    "content", "Protein helps build and repair body tissues. Useful sources include dal, beans, chickpeas, soy foods, milk, curd, paneer, nuts and seeds. Eggs, fish and lean meat are options for people who eat them. Including different protein sources across meals helps add variety to the diet."
                ),
                Map.of(
                    "heading", "5. Healthy Eating During Menstruation",
                    "content", "Continue eating regular, balanced meals during your period. Include iron-containing foods, fruits, vegetables, whole grains and protein sources. Drink enough fluids. Food cannot treat every cause of menstrual pain or heavy bleeding, so seek medical advice if symptoms are severe."
                ),
                Map.of(
                    "heading", "6. Hydration",
                    "content", "Water supports temperature regulation, digestion and many other body functions. Drink fluids regularly and pay attention to thirst, weather and activity. Water is a good everyday choice. Individual fluid needs vary, especially during hot weather or exercise."
                ),
                Map.of(
                    "heading", "7. Foods to Limit",
                    "content", "Try to limit frequent intake of foods and drinks high in free sugars, excess salt and unhealthy fats. Highly processed snacks and sugary drinks should not replace nutritious meals. A healthy eating pattern is about overall balance, not avoiding every treat."
                ),
                Map.of(
                    "heading", "8. When to Seek Nutrition Advice",
                    "content", "Persistent tiredness, weakness, dizziness, unexplained weight changes or concerns about food intake deserve attention. A healthcare professional can assess possible causes, including anaemia or nutritional deficiencies. Do not start iron tablets or high-dose supplements without appropriate advice."
                )
            ),
            "tips", List.of(
                "Include different coloured vegetables and fruits.",
                "Add pulses, beans or another protein source to meals.",
                "Pair plant-based iron foods with vitamin C-rich foods.",
                "Choose water regularly and avoid relying on sugary drinks."
            ),
            "sources", List.of(
                Map.of("name", "WHO - Healthy Diet", "url", "https://www.who.int/news-room/fact-sheets/detail/healthy-diet"),
                Map.of("name", "WHO - Anaemia", "url", "https://www.who.int/news-room/fact-sheets/detail/ANAEMIA")
            )
        ),

        "health-awareness", Map.of(
            "title", "Women's Health Awareness",
            "subtitle", "Understand common health conditions, prevention and the importance of timely medical care.",
            "intro", "Health awareness helps people recognise changes in their bodies, understand common conditions and make informed decisions about healthcare. Learning about symptoms does not replace diagnosis by a qualified healthcare professional.",
            "sections", List.of(
                Map.of(
                    "heading", "1. PCOS - Polycystic Ovary Syndrome",
                    "content", "PCOS is a common hormonal condition. Possible features include irregular or absent periods, acne, oily skin, excess facial or body hair and difficulty with ovulation. Symptoms vary, and not everyone has the same experience. Diagnosis requires assessment by a healthcare professional; ovarian cysts are not necessary for every diagnosis. Management may include lifestyle support and medical treatment."
                ),
                Map.of(
                    "heading", "2. Anaemia",
                    "content", "Anaemia occurs when the body has too little haemoglobin or too few healthy red blood cells to carry oxygen effectively. Symptoms can include tiredness, weakness, dizziness, breathlessness or difficulty concentrating. Iron deficiency is one possible cause, but anaemia can have other causes too. A blood test and clinical assessment can help identify the cause."
                ),
                Map.of(
                    "heading", "3. Endometriosis",
                    "content", "Endometriosis is a condition in which tissue similar to the lining of the uterus grows outside the uterus. It can cause severe period pain, chronic pelvic pain, pain during sex or bowel movements, and difficulty becoming pregnant. Symptoms differ between individuals. Persistent or severe pain should be discussed with a healthcare professional."
                ),
                Map.of(
                    "heading", "4. Reproductive Health",
                    "content", "Reproductive health includes menstrual health, fertility, pregnancy-related care, prevention and treatment of reproductive tract infections, and access to accurate information. People should be able to ask questions and receive respectful, confidential care from qualified professionals."
                ),
                Map.of(
                    "heading", "5. Cervical Health and HPV",
                    "content", "Persistent infection with certain high-risk types of human papillomavirus (HPV) can cause cervical cancer. HPV vaccination can help prevent infection from important cancer-causing types. Cervical screening can identify changes before cancer develops. Vaccination and screening recommendations depend on age, medical history and national guidance; discuss suitable options with a healthcare professional."
                ),
                Map.of(
                    "heading", "6. Breast Health Awareness",
                    "content", "Become familiar with what is normal for your breasts. Seek medical advice if you notice a new lump, unusual nipple discharge, skin dimpling, a change in breast shape or a persistent change. Many breast changes are not cancer, but new or concerning changes should be assessed."
                ),
                Map.of(
                    "heading", "7. Mental and Emotional Well-being",
                    "content", "Physical and emotional health are connected. Stress, anxiety, low mood, sleep difficulties and body-image concerns deserve attention. Talking to a trusted person or qualified mental-health professional can help. Seek urgent support if you feel unsafe or at risk of harming yourself."
                ),
                Map.of(
                    "heading", "8. Preventive Healthcare",
                    "content", "Preventive care may include age-appropriate vaccinations, health check-ups, screening when recommended, physical activity, balanced nutrition and avoiding tobacco. The right tests and schedule depend on personal risk factors and local medical guidance. Not everyone needs every screening test."
                ),
                Map.of(
                    "heading", "9. When Should You Consult a Doctor?",
                    "content", "Do not ignore persistent pain, unusually heavy bleeding, unexplained weight changes, a new breast lump, unusual discharge, persistent fatigue or symptoms that affect daily life. Seek urgent care for severe sudden pain, fainting, difficulty breathing or heavy bleeding with weakness or dizziness."
                )
            ),
            "tips", List.of(
                "Learn about your body and notice persistent changes.",
                "Do not rely on social media for medical diagnosis.",
                "Keep up with age-appropriate preventive care and vaccination advice.",
                "Speak to a qualified healthcare professional when concerned."
            ),
            "sources", List.of(
                Map.of("name", "WHO - Polycystic Ovary Syndrome", "url", "https://www.who.int/news-room/fact-sheets/detail/polycystic-ovary-syndrome"),
                Map.of("name", "WHO - Anaemia", "url", "https://www.who.int/news-room/fact-sheets/detail/ANAEMIA"),
                Map.of("name", "WHO - Cervical Cancer", "url", "https://www.who.int/news-room/fact-sheets/detail/cervical-cancer")
            )
        )
    );

    @GetMapping("/health/{topic}")
    public String showTopic(
            @PathVariable String topic,
            HttpSession session,
            Model model) {

        String role = (String) session.getAttribute("userRole");

if (!"ADMIN".equals(role) && !"STUDENT".equals(role)) {
    return "redirect:/login";
}

        Map<String, Object> content = topics.get(topic);

        if (content == null) {
            return "redirect:/student/dashboard";
        }
        session.setAttribute("recentHealthTopic", topic);

        model.addAllAttributes(content);
        return "health-content";
    }
}