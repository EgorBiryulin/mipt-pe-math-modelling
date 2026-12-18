/*
 * Task4_ITER_Mag_Field_Simple_2D_AS.java
 */

import com.comsol.model.*;
import com.comsol.model.util.*;

/** Model exported on Dec 16 2026, 13:39 by COMSOL 6.4.0.293. */
public class Task4_ITER_Mag_Field_Simple_2D_AS {

  public static Model run() {
    Model model = ModelUtil.create("Model");

    model
         .modelPath("C:\\0. Users\\YandexDisk\\\u041a\u043e\u043c\u043f\u044c\u044e\u0442\u0435\u0440 DESKTOP-6OBKD3F\\Work\\\u0424\u0438\u0437\u0442\u0435\u0445\\3. \u041a\u0430\u0444\u0435\u0434\u0440\u0430\\\u041a\u0443\u0440\u0441 \u041f\u0440\u0438\u043c\u0435\u043d\u0435\u043d\u0438\u0435 \u0440\u0430\u0441\u0447\u0435\u0442\u043d\u044b\u0445 \u043f\u0430\u043a\u0435\u0442\u043e\u0432 \u0434\u043b\u044f \u0440\u0435\u0448\u0435\u043d\u0438\u044f \u043a\u043e\u043c\u043f\u043b\u0435\u043a\u0441\u043d\u044b\u0445 \u0444\u0438\u0437\u0438\u0447\u0435\u0441\u043a\u0438\u0445 \u0437\u0430\u0434\u0430\u0447\\\u041c\u0430\u0442\u0435\u0440\u0438\u0430\u043b\u044b \u043a\u0443\u0440\u0441\u0430\\\u041c\u043e\u0434\u0435\u043b\u0438 \u0434\u043b\u044f \u043a\u0443\u0440\u0441\u0430\\\u0417\u0430\u0434\u0430\u0447\u0430 4");

    model.label("Task4_ITER_Mag_Field_Simple_2D_AS.mph");

    model.param()
         .set("R_pf1", "3.95 [m]", "\u041f\u043e\u043b\u043e\u0436\u0435\u043d\u0438\u0435 \u0446\u0435\u043d\u0442\u0440\u0430 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param()
         .set("dR_pf1", "0.97 [m]", "\u0420\u0430\u0437\u043c\u0435\u0440 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param()
         .set("Z_pf1", "7.56 [m]", "\u041f\u043e\u043b\u043e\u0436\u0435\u043d\u0438\u0435 \u0446\u0435\u043d\u0442\u0440\u0430 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param()
         .set("dZ_pf1", "0.98 [m]", "\u0420\u0430\u0437\u043c\u0435\u0440 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param()
         .set("PF1_coil_n_turns", "400", "\u0427\u0438\u0441\u043b\u043e \u0432\u0438\u0442\u043a\u043e\u0432 \u0432 \u043a\u0430\u0442\u0443\u0448\u043a\u0435");
    model.param()
         .set("R_pf2", "8.31 [m]", "\u041f\u043e\u043b\u043e\u0436\u0435\u043d\u0438\u0435 \u0446\u0435\u043d\u0442\u0440\u0430 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param()
         .set("dR_pf2", "0.65 [m]", "\u0420\u0430\u0437\u043c\u0435\u0440 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param()
         .set("Z_pf2", "6.53 [m]", "\u041f\u043e\u043b\u043e\u0436\u0435\u043d\u0438\u0435 \u0446\u0435\u043d\u0442\u0440\u0430 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param()
         .set("dZ_pf2", "0.6 [m]", "\u0420\u0430\u0437\u043c\u0435\u0440 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param()
         .set("PF2_coil_n_turns", "400", "\u0427\u0438\u0441\u043b\u043e \u0432\u0438\u0442\u043a\u043e\u0432 \u0432 \u043a\u0430\u0442\u0443\u0448\u043a\u0435");
    model.param()
         .set("R_pf3", "11.94 [m]", "\u041f\u043e\u043b\u043e\u0436\u0435\u043d\u0438\u0435 \u0446\u0435\u043d\u0442\u0440\u0430 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param()
         .set("dR_pf3", "0.71 [m]", "\u0420\u0430\u0437\u043c\u0435\u0440 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param()
         .set("Z_pf3", "3.27 [m]", "\u041f\u043e\u043b\u043e\u0436\u0435\u043d\u0438\u0435 \u0446\u0435\u043d\u0442\u0440\u0430 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param()
         .set("dZ_pf3", "1.13 [m]", "\u0420\u0430\u0437\u043c\u0435\u0440 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param()
         .set("PF3_coil_n_turns", "300", "\u0427\u0438\u0441\u043b\u043e \u0432\u0438\u0442\u043a\u043e\u0432 \u0432 \u043a\u0430\u0442\u0443\u0448\u043a\u0435");
    model.param()
         .set("R_pf4", "11.91 [m]", "\u041f\u043e\u043b\u043e\u0436\u0435\u043d\u0438\u0435 \u0446\u0435\u043d\u0442\u0440\u0430 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param()
         .set("dR_pf4", "0.65 [m]", "\u0420\u0430\u0437\u043c\u0435\u0440 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param()
         .set("Z_pf4", "-2.24 [m]", "\u041f\u043e\u043b\u043e\u0436\u0435\u043d\u0438\u0435 \u0446\u0435\u043d\u0442\u0440\u0430 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param()
         .set("dZ_pf4", "1.13 [m]", "\u0420\u0430\u0437\u043c\u0435\u0440 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param()
         .set("PF4_coil_n_turns", "300", "\u0427\u0438\u0441\u043b\u043e \u0432\u0438\u0442\u043a\u043e\u0432 \u0432 \u043a\u0430\u0442\u0443\u0448\u043a\u0435");
    model.param()
         .set("R_pf5", "8.4 [m]", "\u041f\u043e\u043b\u043e\u0436\u0435\u043d\u0438\u0435 \u0446\u0435\u043d\u0442\u0440\u0430 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param()
         .set("dR_pf5", "0.82 [m]", "\u0420\u0430\u0437\u043c\u0435\u0440 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param()
         .set("Z_pf5", "-6.73 [m]", "\u041f\u043e\u043b\u043e\u0436\u0435\u043d\u0438\u0435 \u0446\u0435\u043d\u0442\u0440\u0430 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param()
         .set("dZ_pf5", "0.95 [m]", "\u0420\u0430\u0437\u043c\u0435\u0440 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param()
         .set("PF5_coil_n_turns", "300", "\u0427\u0438\u0441\u043b\u043e \u0432\u0438\u0442\u043a\u043e\u0432 \u0432 \u043a\u0430\u0442\u0443\u0448\u043a\u0435");
    model.param()
         .set("R_pf6", "4.29 [m]", "\u041f\u043e\u043b\u043e\u0436\u0435\u043d\u0438\u0435 \u0446\u0435\u043d\u0442\u0440\u0430 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param()
         .set("dR_pf6", "1.63 [m]", "\u0420\u0430\u0437\u043c\u0435\u0440 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param()
         .set("Z_pf6", "-7.56 [m]", "\u041f\u043e\u043b\u043e\u0436\u0435\u043d\u0438\u0435 \u0446\u0435\u043d\u0442\u0440\u0430 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param()
         .set("dZ_pf6", "0.98 [m]", "\u0420\u0430\u0437\u043c\u0435\u0440 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param()
         .set("PF6_coil_n_turns", "300", "\u0427\u0438\u0441\u043b\u043e \u0432\u0438\u0442\u043a\u043e\u0432 \u0432 \u043a\u0430\u0442\u0443\u0448\u043a\u0435");
    model.param().group().create("par5");
    model.param("par5")
         .set("R_CS3U", "1.69 [m]", "\u041f\u043e\u043b\u043e\u0436\u0435\u043d\u0438\u0435 \u0446\u0435\u043d\u0442\u0440\u0430 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param("par5")
         .set("dR_CS3U", "0.75 [m]", "\u0420\u0430\u0437\u043c\u0435\u0440 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param("par5")
         .set("Z_CS3U", "5.0 [m]", "\u041f\u043e\u043b\u043e\u0436\u0435\u043d\u0438\u0435 \u0446\u0435\u043d\u0442\u0440\u0430 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param("par5")
         .set("dZ_CS3U", "2.0 [m]", "\u0420\u0430\u0437\u043c\u0435\u0440 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param("par5")
         .set("R_CS2U", "1.69 [m]", "\u041f\u043e\u043b\u043e\u0436\u0435\u043d\u0438\u0435 \u0446\u0435\u043d\u0442\u0440\u0430 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param("par5")
         .set("dR_CS2U", "0.75 [m]", "\u0420\u0430\u0437\u043c\u0435\u0440 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param("par5")
         .set("Z_CS2U", "3.0 [m]", "\u041f\u043e\u043b\u043e\u0436\u0435\u043d\u0438\u0435 \u0446\u0435\u043d\u0442\u0440\u0430 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param("par5")
         .set("dZ_CS2U", "2.0 [m]", "\u0420\u0430\u0437\u043c\u0435\u0440 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param("par5")
         .set("R_CS1U", "1.69 [m]", "\u041f\u043e\u043b\u043e\u0436\u0435\u043d\u0438\u0435 \u0446\u0435\u043d\u0442\u0440\u0430 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param("par5")
         .set("dR_CS1U", "0.75 [m]", "\u0420\u0430\u0437\u043c\u0435\u0440 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param("par5")
         .set("Z_CS1U", "1.0 [m]", "\u041f\u043e\u043b\u043e\u0436\u0435\u043d\u0438\u0435 \u0446\u0435\u043d\u0442\u0440\u0430 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param("par5")
         .set("dZ_CS1U", "2.0 [m]", "\u0420\u0430\u0437\u043c\u0435\u0440 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param("par5")
         .set("R_CS1L", "1.69 [m]", "\u041f\u043e\u043b\u043e\u0436\u0435\u043d\u0438\u0435 \u0446\u0435\u043d\u0442\u0440\u0430 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param("par5")
         .set("dR_CS1L", "0.75 [m]", "\u0420\u0430\u0437\u043c\u0435\u0440 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param("par5")
         .set("Z_CS1L", "-1.0 [m]", "\u041f\u043e\u043b\u043e\u0436\u0435\u043d\u0438\u0435 \u0446\u0435\u043d\u0442\u0440\u0430 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param("par5")
         .set("dZ_CS1L", "2.0 [m]", "\u0420\u0430\u0437\u043c\u0435\u0440 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param("par5")
         .set("R_CS2L", "1.69 [m]", "\u041f\u043e\u043b\u043e\u0436\u0435\u043d\u0438\u0435 \u0446\u0435\u043d\u0442\u0440\u0430 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param("par5")
         .set("dR_CS2L", "0.75 [m]", "\u0420\u0430\u0437\u043c\u0435\u0440 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param("par5")
         .set("Z_CS2L", "-3.0 [m]", "\u041f\u043e\u043b\u043e\u0436\u0435\u043d\u0438\u0435 \u0446\u0435\u043d\u0442\u0440\u0430 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param("par5")
         .set("dZ_CS2L", "2.0 [m]", "\u0420\u0430\u0437\u043c\u0435\u0440 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param("par5")
         .set("R_CS3L", "1.69 [m]", "\u041f\u043e\u043b\u043e\u0436\u0435\u043d\u0438\u0435 \u0446\u0435\u043d\u0442\u0440\u0430 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param("par5")
         .set("dR_CS3L", "0.75 [m]", "\u0420\u0430\u0437\u043c\u0435\u0440 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param("par5")
         .set("Z_CS3L", "-5.0 [m]", "\u041f\u043e\u043b\u043e\u0436\u0435\u043d\u0438\u0435 \u0446\u0435\u043d\u0442\u0440\u0430 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param("par5")
         .set("dZ_CS3L", "2.0 [m]", "\u0420\u0430\u0437\u043c\u0435\u0440 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param("par5")
         .set("CS_coil_n_turns", "549", "\u0427\u0438\u0441\u043b\u043e \u0432\u0438\u0442\u043a\u043e\u0432 \u0432 \u043a\u0430\u0436\u0434\u043e\u0439 \u043a\u0430\u0442\u0443\u0448\u043a\u0435 \u0446\u0435\u043d\u0442\u0440\u0430\u043b\u044c\u043d\u043e\u0433\u043e \u0441\u043e\u043b\u0435\u043d\u043e\u0438\u0434\u0430");
    model.param().group().create("par4");
    model.param("par4")
         .set("air_R", "25[m]", "\u0420\u0430\u0434\u0438\u0443\u0441 \u0434\u043e\u043c\u0435\u043d\u0430 (\u0441\u0432\u043e\u0431\u043e\u0434\u043d\u043e\u0435 \u043f\u0440\u043e\u0441\u0442\u0440\u0430\u043d\u0441\u0442\u0432\u043e)");
    model.param().group().create("par2");
    model.param("par2")
         .set("PF1_I", "4.91 [MA]", "\u0427\u0438\u0441\u043b\u043e \u041c\u0410*\u0432\u0438\u0442\u043a\u043e\u0432 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param("par2")
         .set("PF2_I", "-2.04 [MA]", "\u0427\u0438\u0441\u043b\u043e \u041c\u0410*\u0432\u0438\u0442\u043a\u043e\u0432 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param("par2")
         .set("PF3_I", "-6.52 [MA]", "\u0427\u0438\u0441\u043b\u043e \u041c\u0410*\u0432\u0438\u0442\u043a\u043e\u0432 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param("par2")
         .set("PF4_I", "-4.69 [MA]", "\u0427\u0438\u0441\u043b\u043e \u041c\u0410*\u0432\u0438\u0442\u043a\u043e\u0432 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param("par2")
         .set("PF5_I", "-7.54 [MA]", "\u0427\u0438\u0441\u043b\u043e \u041c\u0410*\u0432\u0438\u0442\u043a\u043e\u0432 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param("par2")
         .set("PF6_I", "17.2 [MA]", "\u0427\u0438\u0441\u043b\u043e \u041c\u0410*\u0432\u0438\u0442\u043a\u043e\u0432 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param("par2")
         .set("CS3U_I", "-0.40 [MA]", "\u0427\u0438\u0441\u043b\u043e \u041c\u0410*\u0432\u0438\u0442\u043a\u043e\u0432 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param("par2")
         .set("CS2U_I", "-9.68 [MA]", "\u0427\u0438\u0441\u043b\u043e \u041c\u0410*\u0432\u0438\u0442\u043a\u043e\u0432 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param("par2")
         .set("CS1U_I", "-20.09 [MA]", "\u0427\u0438\u0441\u043b\u043e \u041c\u0410*\u0432\u0438\u0442\u043a\u043e\u0432 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param("par2")
         .set("CS1L_I", "-20.09 [MA]", "\u0427\u0438\u0441\u043b\u043e \u041c\u0410*\u0432\u0438\u0442\u043a\u043e\u0432 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param("par2")
         .set("CS2L_I", "-9.50 [MA]", "\u0427\u0438\u0441\u043b\u043e \u041c\u0410*\u0432\u0438\u0442\u043a\u043e\u0432 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param("par2")
         .set("CS3L_I", "3.22 [MA]", "\u0427\u0438\u0441\u043b\u043e \u041c\u0410*\u0432\u0438\u0442\u043a\u043e\u0432 \u043a\u0430\u0442\u0443\u0448\u043a\u0438");
    model.param().group().create("par6");
    model.param("par6")
         .set("plasma_I_ref", "15 [MA]", "\u041f\u043e\u043b\u043d\u044b\u0439 \u0442\u043e\u0440\u043e\u0438\u0434\u0430\u043b\u044c\u043d\u044b\u0439 \u0442\u043e\u043a \u043f\u043b\u0430\u0437\u043c\u044b");
    model.param("par6")
         .set("plasma_r_ref", "6.2[m]", "R0 \u0432 \u043f\u0440\u043e\u0444\u0438\u043b\u0435 \u0442\u043e\u043a\u0430 \u0438 \u0446\u0435\u043d\u0442\u0440 \u043d\u0430\u0447\u0430\u043b\u044c\u043d\u043e\u0433\u043e \u043f\u0440\u043e\u0444\u0438\u043b\u044f J0 \u043f\u043e R");
    model.param("par6")
         .set("plasma_z_ref", "0.5[m]", "\u0426\u0435\u043d\u0442\u0440 J0 \u043f\u043e Z \u0438 \u0446\u0435\u043b\u044c \u0434\u043b\u044f Z \u043c\u0430\u0433\u043d\u0438\u0442\u043d\u043e\u0439 \u043e\u0441\u0438 (\u043e\u0433\u0440\u0430\u043d\u0438\u0447\u0435\u043d\u0438\u0435 \u0447\u0435\u0440\u0435\u0437 Ivs)");
    model.param("par6")
         .set("am", "1", "\u041f\u043e\u043a\u0430\u0437\u0430\u0442\u0435\u043b\u0438 \u043f\u0440\u043e\u0444\u0438\u043b\u044f g = (1\u2212\u03c8_N^am)^an, \u043a\u0440\u0443\u0442\u0438\u0437\u043d\u0430 \u0441\u043f\u0430\u0434\u0430 \u043f\u0440\u043e\u0444\u0438\u043b\u044f \u0443 \u0433\u0440\u0430\u043d\u0438\u0446\u044b");
    model.param("par6")
         .set("an", "0.95", "\u041f\u043e\u043a\u0430\u0437\u0430\u0442\u0435\u043b\u0438 \u043f\u0440\u043e\u0444\u0438\u043b\u044f g = (1\u2212\u03c8_N^am)^an, \u043f\u0438\u043a\u0438\u0440\u043e\u0432\u0430\u043d\u043d\u043e\u0441\u0442\u044c \u043f\u0440\u043e\u0444\u0438\u043b\u044f");
    model.param("par6")
         .set("ap", "1.85[m]", "\u041c\u0430\u043b\u0430\u044f \u043f\u043e\u043b\u0443\u043e\u0441\u044c \u043d\u0430\u0447\u0430\u043b\u044c\u043d\u043e\u0433\u043e \u043f\u0440\u043e\u0444\u0438\u043b\u044f J0");
    model.param("par6")
         .set("kap", "1.8", "\u0412\u044b\u0442\u044f\u043d\u0443\u0442\u043e\u0441\u0442\u044c \u043d\u0430\u0447\u0430\u043b\u044c\u043d\u043e\u0433\u043e \u043f\u0440\u043e\u0444\u0438\u043b\u044f J0");
    model.param("par6")
         .set("n0", "0.9", "\u041f\u0438\u043a\u0438\u0440\u043e\u0432\u0430\u043d\u043d\u043e\u0441\u0442\u044c \u043d\u0430\u0447\u0430\u043b\u044c\u043d\u043e\u0433\u043e \u043f\u0440\u043e\u0444\u0438\u043b\u044f J0");
    model.param("par6")
         .set("rX0", "5.2[m]", "\u0426\u0435\u043d\u0442\u0440 \u043a\u0440\u0443\u0433\u0430 \u043f\u043e\u043b\u043e\u0436\u0435\u043d\u0438\u044f X-\u0442\u043e\u0447\u043a\u0438");
    model.param("par6")
         .set("zX0", "-3.3[m]", "\u0426\u0435\u043d\u0442\u0440 \u043a\u0440\u0443\u0433\u0430 \u043f\u043e\u043b\u043e\u0436\u0435\u043d\u0438\u044f X-\u0442\u043e\u0447\u043a\u0438");
    model.param("par6")
         .set("dXr", "0.8[m]", "\u041f\u043e\u043b\u0443\u0440\u0430\u0437\u043c\u0435\u0440\u044b \u0431\u043e\u043a\u0441\u0430 \u043f\u043e\u0438\u0441\u043a\u0430 X-\u0442\u043e\u0447\u043a\u0438");
    model.param("par6")
         .set("dXz", "0.8[m]", "\u041f\u043e\u043b\u0443\u0440\u0430\u0437\u043c\u0435\u0440\u044b \u0431\u043e\u043a\u0441\u0430 \u043f\u043e\u0438\u0441\u043a\u0430 X-\u0442\u043e\u0447\u043a\u0438");
    model.param("par6")
         .set("sigB", "0.01[T]", "\u0428\u0438\u0440\u0438\u043d\u0430 \u0432\u0435\u0441\u0430 \u043f\u0440\u0438 \u043f\u043e\u0438\u0441\u043a\u0435 X-\u0442\u043e\u0447\u043a\u0438 \u043f\u043e |B_p|");
    model.param().label("PF Geometry Parameters");
    model.param("par5").label("CS Geometry Parameters");
    model.param("par4").label("Free Space Geometry");
    model.param("par2").label("Currents Parameters");
    model.param("par6").label("Plasma Geometry Parameters");

    model.component().create("comp1", true);

    model.component("comp1").geom().create("geom1", 2);

    model.result().table().create("evl2", "Table");
    model.result().table().create("tbl1", "Table");
    model.result().table().create("tbl2", "Table");
    model.result().table().create("tbl3", "Table");
    model.result().table().create("tbl4", "Table");
    model.result().table().create("tbl5", "Table");
    model.result().table().create("tbl6", "Table");
    model.result().table().create("tbl7", "Table");
    model.result().table().create("tbl8", "Table");

    model.component("comp1").geom("geom1").axisymmetric(true);

    model.component("comp1").mesh().create("mesh1");

    model.component("comp1").geom("geom1").useConstrDim(true);
    model.component("comp1").geom("geom1").create("r1", "Rectangle");
    model.component("comp1").geom("geom1").feature("r1").label("RPF1");
    model.component("comp1").geom("geom1").feature("r1").set("size", new String[]{"dR_pf1", "dZ_pf1"});
    model.component("comp1").geom("geom1").feature("r1").set("base", "center");
    model.component("comp1").geom("geom1").feature("r1").set("pos", new String[]{"R_pf1", "Z_pf1"});
    model.component("comp1").geom("geom1").create("r2", "Rectangle");
    model.component("comp1").geom("geom1").feature("r2").label("RPF2");
    model.component("comp1").geom("geom1").feature("r2").set("size", new String[]{"dR_pf2", "dZ_pf2"});
    model.component("comp1").geom("geom1").feature("r2").set("base", "center");
    model.component("comp1").geom("geom1").feature("r2").set("pos", new String[]{"R_pf2", "Z_pf2"});
    model.component("comp1").geom("geom1").create("r3", "Rectangle");
    model.component("comp1").geom("geom1").feature("r3").label("RPF3");
    model.component("comp1").geom("geom1").feature("r3").set("size", new String[]{"dR_pf3", "dZ_pf3"});
    model.component("comp1").geom("geom1").feature("r3").set("base", "center");
    model.component("comp1").geom("geom1").feature("r3").set("pos", new String[]{"R_pf3", "Z_pf3"});
    model.component("comp1").geom("geom1").create("r4", "Rectangle");
    model.component("comp1").geom("geom1").feature("r4").label("RPF4");
    model.component("comp1").geom("geom1").feature("r4").set("size", new String[]{"dR_pf4", "dZ_pf4"});
    model.component("comp1").geom("geom1").feature("r4").set("base", "center");
    model.component("comp1").geom("geom1").feature("r4").set("pos", new String[]{"R_pf4", "Z_pf4"});
    model.component("comp1").geom("geom1").create("r5", "Rectangle");
    model.component("comp1").geom("geom1").feature("r5").label("RPF5");
    model.component("comp1").geom("geom1").feature("r5").set("size", new String[]{"dR_pf5", "dZ_pf5"});
    model.component("comp1").geom("geom1").feature("r5").set("base", "center");
    model.component("comp1").geom("geom1").feature("r5").set("pos", new String[]{"R_pf5", "Z_pf5"});
    model.component("comp1").geom("geom1").create("r6", "Rectangle");
    model.component("comp1").geom("geom1").feature("r6").label("RPF6");
    model.component("comp1").geom("geom1").feature("r6").set("size", new String[]{"dR_pf6", "dZ_pf6"});
    model.component("comp1").geom("geom1").feature("r6").set("base", "center");
    model.component("comp1").geom("geom1").feature("r6").set("pos", new String[]{"R_pf6", "Z_pf6"});
    model.component("comp1").geom("geom1").create("r7", "Rectangle");
    model.component("comp1").geom("geom1").feature("r7").label("CS3U");
    model.component("comp1").geom("geom1").feature("r7").set("size", new String[]{"dR_CS3U", "dZ_CS3U"});
    model.component("comp1").geom("geom1").feature("r7").set("base", "center");
    model.component("comp1").geom("geom1").feature("r7").set("pos", new String[]{"R_CS3U", "Z_CS3U"});
    model.component("comp1").geom("geom1").create("r8", "Rectangle");
    model.component("comp1").geom("geom1").feature("r8").label("CS2U");
    model.component("comp1").geom("geom1").feature("r8").set("size", new String[]{"dR_CS2U", "dZ_CS2U"});
    model.component("comp1").geom("geom1").feature("r8").set("base", "center");
    model.component("comp1").geom("geom1").feature("r8").set("pos", new String[]{"R_CS2U", "Z_CS2U"});
    model.component("comp1").geom("geom1").create("r9", "Rectangle");
    model.component("comp1").geom("geom1").feature("r9").label("CS1U");
    model.component("comp1").geom("geom1").feature("r9").set("size", new String[]{"dR_CS1U", "dZ_CS1U"});
    model.component("comp1").geom("geom1").feature("r9").set("base", "center");
    model.component("comp1").geom("geom1").feature("r9").set("pos", new String[]{"R_CS1U", "Z_CS1U"});
    model.component("comp1").geom("geom1").create("r10", "Rectangle");
    model.component("comp1").geom("geom1").feature("r10").label("CS1L");
    model.component("comp1").geom("geom1").feature("r10").set("size", new String[]{"dR_CS1L", "dZ_CS1L"});
    model.component("comp1").geom("geom1").feature("r10").set("base", "center");
    model.component("comp1").geom("geom1").feature("r10").set("pos", new String[]{"R_CS1L", "Z_CS1L"});
    model.component("comp1").geom("geom1").create("r11", "Rectangle");
    model.component("comp1").geom("geom1").feature("r11").label("CS2L");
    model.component("comp1").geom("geom1").feature("r11").set("size", new String[]{"dR_CS2L", "dZ_CS2L"});
    model.component("comp1").geom("geom1").feature("r11").set("base", "center");
    model.component("comp1").geom("geom1").feature("r11").set("pos", new String[]{"R_CS2L", "Z_CS2L"});
    model.component("comp1").geom("geom1").create("r12", "Rectangle");
    model.component("comp1").geom("geom1").feature("r12").label("CS3L");
    model.component("comp1").geom("geom1").feature("r12").set("size", new String[]{"dR_CS3L", "dZ_CS3L"});
    model.component("comp1").geom("geom1").feature("r12").set("base", "center");
    model.component("comp1").geom("geom1").feature("r12").set("pos", new String[]{"R_CS3L", "Z_CS3L"});
    model.component("comp1").geom("geom1").create("c1", "Circle");
    model.component("comp1").geom("geom1").feature("c1").label("Field Free Space ");
    model.component("comp1").geom("geom1").feature("c1").set("r", "air_R");
    model.component("comp1").geom("geom1").feature("c1").set("angle", 180);
    model.component("comp1").geom("geom1").feature("c1").set("rot", -90);
    model.component("comp1").geom("geom1").create("c2", "Circle");
    model.component("comp1").geom("geom1").feature("c2").label("Artificial Domain");
    model.component("comp1").geom("geom1").feature("c2").set("r", "air_R+1");
    model.component("comp1").geom("geom1").feature("c2").set("angle", 180);
    model.component("comp1").geom("geom1").feature("c2").set("rot", -90);
    model.component("comp1").geom("geom1").create("ic1", "InterpolationCurve");
    model.component("comp1").geom("geom1").feature("ic1").label("ITER first wall limiter p.1");
    model.component("comp1").geom("geom1").feature("ic1")
         .set("table", new String[][]{{"4.04550", "-2.50630"}, 
         {"4.04550", "-1.50000"}, 
         {"4.04550", "-0.48360"}, 
         {"4.04550", "0.53280"}, 
         {"4.04550", "1.54920"}, 
         {"4.04550", "2.56560"}, 
         {"4.04550", "3.58200"}, 
         {"4.31090", "4.32400"}, 
         {"4.90370", "4.71150"}, 
         {"5.75380", "4.53230"}, 
         {"6.58700", "3.89340"}, 
         {"7.46720", "3.08330"}, 
         {"7.93380", "2.40240"}, 
         {"8.27030", "1.68140"}, 
         {"8.39440", "0.63290"}, 
         {"8.30630", "-0.42150"}, 
         {"7.89870", "-1.34170"}, 
         {"7.28290", "-2.25700"}, 
         {"6.26650", "-3.04610"}});
    model.component("comp1").geom("geom1").create("ic2", "InterpolationCurve");
    model.component("comp1").geom("geom1").feature("ic2").label("ITER first wall limiter p.2");
    model.component("comp1").geom("geom1").feature("ic2")
         .set("table", new String[][]{{"6.17100", "-3.23500"}, 
         {"5.98210", "-3.28220"}, 
         {"5.81500", "-3.38230"}, 
         {"5.68420", "-3.52650"}, 
         {"5.60080", "-3.70240"}, 
         {"5.57200", "-3.89500"}, 
         {"5.56900", "-3.99610"}, 
         {"5.56600", "-4.09620"}, 
         {"5.56500", "-4.24940"}, 
         {"5.56500", "-4.40260"}, 
         {"5.56500", "-4.55590"}});
    model.component("comp1").geom("geom1").create("ic3", "InterpolationCurve");
    model.component("comp1").geom("geom1").feature("ic3").label("ITER first wall limiter p.3");
    model.component("comp1").geom("geom1").feature("ic3")
         .set("table", new String[][]{{"5.26900", "-4.26360"}, 
         {"5.26800", "-4.12440"}, 
         {"5.25290", "-3.98520"}, 
         {"5.14960", "-3.83820"}, 
         {"4.99820", "-3.74140"}, 
         {"4.82150", "-3.70900"}, 
         {"4.64560", "-3.74600"}, 
         {"4.56200", "-3.82760"}, 
         {"4.49180", "-3.90920"}});
    model.component("comp1").geom("geom1").create("ic4", "InterpolationCurve");
    model.component("comp1").geom("geom1").feature("ic4").label("ITER first wall limiter p.4");
    model.component("comp1").geom("geom1").feature("ic4")
         .set("table", new String[][]{{"4.17990", "-3.88470"}, 
         {"4.24570", "-3.74970"}, 
         {"4.31100", "-3.61480"}, 
         {"4.37500", "-3.47990"}, 
         {"4.41020", "-3.40480"}, 
         {"4.46700", "-3.28010"}, 
         {"4.51570", "-3.11390"}, 
         {"4.50660", "-2.94100"}, 
         {"4.44080", "-2.78080"}, 
         {"4.32570", "-2.65140"}, 
         {"4.17420", "-2.56740"}});
    model.component("comp1").geom("geom1").create("ls1", "LineSegment");
    model.component("comp1").geom("geom1").feature("ls1").selection("vertex1").set("ic1(1)", 2);
    model.component("comp1").geom("geom1").feature("ls1").selection("vertex2").set("ic2(1)", 1);
    model.component("comp1").geom("geom1").create("ls2", "LineSegment");
    model.component("comp1").geom("geom1").feature("ls2").selection("vertex1").set("ic2(1)", 2);
    model.component("comp1").geom("geom1").feature("ls2").selection("vertex2").set("ic3(1)", 1);
    model.component("comp1").geom("geom1").create("ls3", "LineSegment");
    model.component("comp1").geom("geom1").feature("ls3").selection("vertex1").set("ic3(1)", 2);
    model.component("comp1").geom("geom1").feature("ls3").selection("vertex2").set("ic4(1)", 1);
    model.component("comp1").geom("geom1").create("ls4", "LineSegment");
    model.component("comp1").geom("geom1").feature("ls4").selection("vertex1").set("ic4(1)", 2);
    model.component("comp1").geom("geom1").feature("ls4").selection("vertex2").set("ic1(1)", 1);
    model.component("comp1").geom("geom1").create("ic5", "InterpolationCurve");
    model.component("comp1").geom("geom1").feature("ic5").label("ITER VV inner shell inside");
    model.component("comp1").geom("geom1").feature("ic5").set("type", "closed");
    model.component("comp1").geom("geom1").feature("ic5")
         .set("table", new String[][]{{"3.56980", "0.02820"}, 
         {"3.56980", "0.16849"}, 
         {"3.56980", "0.30955"}, 
         {"3.56980", "0.45272"}, 
         {"3.56980", "0.59933"}, 
         {"3.56980", "0.75072"}, 
         {"3.56980", "0.90823"}, 
         {"3.56980", "1.07359"}, 
         {"3.56980", "1.24882"}, 
         {"3.56981", "1.43632"}, 
         {"3.56979", "1.63920"}, 
         {"3.56976", "1.86109"}, 
         {"3.56987", "2.10666"}, 
         {"3.56982", "2.38272"}, 
         {"3.56953", "2.69791"}, 
         {"3.57068", "3.06148"}, 
         {"3.56779", "3.49918"}, 
         {"3.61392", "3.94339"}, 
         {"3.74904", "4.30800"}, 
         {"3.94855", "4.60417"}, 
         {"4.19445", "4.84014"}, 
         {"4.47568", "5.01455"}, 
         {"4.78184", "5.12596"}, 
         {"5.10304", "5.17217"}, 
         {"5.42952", "5.15182"}, 
         {"5.75113", "5.06169"}, 
         {"6.05740", "4.90116"}, 
         {"6.34170", "4.70791"}, 
         {"6.60727", "4.52267"}, 
         {"6.85821", "4.34942"}, 
         {"7.09453", "4.17519"}, 
         {"7.31480", "3.99239"}, 
         {"7.51920", "3.80260"}, 
         {"7.70810", "3.60721"}, 
         {"7.88189", "3.40719"}, 
         {"8.04099", "3.20354"}, 
         {"8.18600", "2.99725"}, 
         {"8.31748", "2.78910"}, 
         {"8.43598", "2.57973"}, 
         {"8.54198", "2.36963"}, 
         {"8.63620", "2.15938"}, 
         {"8.71956", "1.94955"}, 
         {"8.79151", "1.73980"}, 
         {"8.85058", "1.52942"}, 
         {"8.89476", "1.31837"}, 
         {"8.92399", "1.10742"}, 
         {"8.94258", "0.89871"}, 
         {"8.95325", "0.69322"}, 
         {"8.95663", "0.49068"}, 
         {"8.95327", "0.29074"}, 
         {"8.94289", "0.09310"}, 
         {"8.92259", "-0.10239"}, 
         {"8.88833", "-0.29495"}, 
         {"8.83540", "-0.48234"}, 
         {"8.76619", "-0.66355"}, 
         {"8.68896", "-0.83887"}, 
         {"8.60923", "-1.01025"}, 
         {"8.53066", "-1.18023"}, 
         {"8.45321", "-1.35032"}, 
         {"8.37510", "-1.52152"}, 
         {"8.29553", "-1.69518"}, 
         {"8.21417", "-1.87282"}, 
         {"8.13034", "-2.05609"}, 
         {"8.04316", "-2.24674"}, 
         {"7.95164", "-2.44679"}, 
         {"7.85469", "-2.65860"}, 
         {"7.75105", "-2.88533"}, 
         {"7.63900", "-3.13021"}, 
         {"7.51637", "-3.39744"}, 
         {"7.37977", "-3.69189"}, 
         {"7.21383", "-3.98354"}, 
         {"7.01115", "-4.24792"}, 
         {"6.77670", "-4.48256"}, 
         {"6.51451", "-4.68368"}, 
         {"6.22895", "-4.84795"}, 
         {"5.92508", "-4.97284"}, 
         {"5.60810", "-5.05641"}, 
         {"5.28321", "-5.09892"}, 
         {"4.95742", "-5.08938"}, 
         {"4.64073", "-5.01637"}, 
         {"4.34338", "-4.87772"}, 
         {"4.07542", "-4.67639"}, 
         {"3.84866", "-4.41233"}, 
         {"3.67553", "-4.08485"}, 
         {"3.57913", "-3.68102"}, 
         {"3.56999", "-3.21519"}, 
         {"3.56973", "-2.81554"}, 
         {"3.56982", "-2.47423"}, 
         {"3.56980", "-2.17805"}, 
         {"3.56979", "-1.91648"}, 
         {"3.56980", "-1.68206"}, 
         {"3.56980", "-1.46920"}, 
         {"3.56980", "-1.27363"}, 
         {"3.56980", "-1.09190"}, 
         {"3.56980", "-0.92134"}, 
         {"3.56980", "-0.75964"}, 
         {"3.56980", "-0.60513"}, 
         {"3.56980", "-0.45622"}, 
         {"3.56980", "-0.31134"}, 
         {"3.56980", "-0.16890"}, 
         {"3.56980", "0.02820"}});
    model.component("comp1").geom("geom1").create("ic6", "InterpolationCurve");
    model.component("comp1").geom("geom1").feature("ic6").label("ITER VV inner shell outside");
    model.component("comp1").geom("geom1").feature("ic6").set("type", "closed");

    return model;
  }

  public static Model run2(Model model) {
    model.component("comp1").geom("geom1").feature("ic6")
         .set("table", new String[][]{{"3.50980", "0.42250"}, 
         {"3.50981", "0.56842"}, 
         {"3.50980", "0.71801"}, 
         {"3.50980", "0.87288"}, 
         {"3.50980", "1.03467"}, 
         {"3.50980", "1.20499"}, 
         {"3.50981", "1.38564"}, 
         {"3.50980", "1.57916"}, 
         {"3.50977", "1.78843"}, 
         {"3.50981", "2.01709"}, 
         {"3.50990", "2.26976"}, 
         {"3.50954", "2.55342"}, 
         {"3.51023", "2.87396"}, 
         {"3.50889", "3.24726"}, 
         {"3.51521", "3.67428"}, 
         {"3.58570", "4.07319"}, 
         {"3.73195", "4.40213"}, 
         {"3.93059", "4.67616"}, 
         {"4.16995", "4.89727"}, 
         {"4.44038", "5.06505"}, 
         {"4.73409", "5.17566"}, 
         {"5.04228", "5.22957"}, 
         {"5.35700", "5.22481"}, 
         {"5.66956", "5.15621"}, 
         {"5.97124", "5.02113"}, 
         {"6.25421", "4.84189"}, 
         {"6.51788", "4.65731"}, 
         {"6.76646", "4.48663"}, 
         {"7.00186", "4.32085"}, 
         {"7.22283", "4.14939"}, 
         {"7.42900", "3.97065"}, 
         {"7.62066", "3.78625"}, 
         {"7.79817", "3.59720"}, 
         {"7.96181", "3.40421"}, 
         {"8.11206", "3.20829"}, 
         {"8.24945", "3.01024"}, 
         {"8.37449", "2.81076"}, 
         {"8.48770", "2.61037"}, 
         {"8.58951", "2.40952"}, 
         {"8.68050", "2.20867"}, 
         {"8.76152", "2.00833"}, 
         {"8.83250", "1.80843"}, 
         {"8.89228", "1.60829"}, 
         {"8.93937", "1.40767"}, 
         {"8.97250", "1.20684"}, 
         {"8.99424", "1.00729"}, 
         {"9.00832", "0.81069"}, 
         {"9.01612", "0.61701"}, 
         {"9.01793", "0.42587"}, 
         {"9.01295", "0.23704"}, 
         {"9.00023", "0.05033"}, 
         {"8.97874", "-0.13442"}, 
         {"8.94524", "-0.31632"}, 
         {"8.89492", "-0.49353"}, 
         {"8.83011", "-0.66527"}, 
         {"8.75775", "-0.83168"}, 
         {"8.68261", "-0.99430"}, 
         {"8.60810", "-1.15533"}, 
         {"8.53473", "-1.31617"}, 
         {"8.46110", "-1.47773"}, 
         {"8.38631", "-1.64107"}, 
         {"8.31007", "-1.80746"}, 
         {"8.23192", "-1.97825"}, 
         {"8.15115", "-2.15488"}, 
         {"8.06698", "-2.33893"}, 
         {"7.97852", "-2.53219"}, 
         {"7.88482", "-2.73698"}, 
         {"7.78472", "-2.95608"}, 
         {"7.67655", "-3.19207"}, 
         {"7.55865", "-3.44967"}, 
         {"7.42772", "-3.73208"}, 
         {"7.26896", "-4.00941"}, 
         {"7.07746", "-4.26325"}, 
         {"6.85709", "-4.49149"}, 
         {"6.61099", "-4.69042"}, 
         {"6.34291", "-4.85700"}, 
         {"6.05690", "-4.98913"}, 
         {"5.75744", "-5.08467"}, 
         {"5.44846", "-5.14330"}, 
         {"5.13514", "-5.16156"}, 
         {"4.82539", "-5.12922"}, 
         {"4.52730", "-5.03784"}, 
         {"4.24888", "-4.89045"}, 
         {"4.00016", "-4.68569"}, 
         {"3.78770", "-4.43098"}, 
         {"3.62459", "-4.12019"}, 
         {"3.52576", "-3.74965"}, 
         {"3.50983", "-3.31606"}, 
         {"3.50980", "-2.92796"}, 
         {"3.50977", "-2.59351"}, 
         {"3.50983", "-2.30017"}, 
         {"3.50979", "-2.03946"}, 
         {"3.50980", "-1.80437"}, 
         {"3.50980", "-1.58994"}, 
         {"3.50980", "-1.39228"}, 
         {"3.50980", "-1.20813"}, 
         {"3.50980", "-1.03510"}, 
         {"3.50980", "-0.87125"}, 
         {"3.50980", "-0.71460"}, 
         {"3.50980", "-0.56320"}, 
         {"3.50980", "0.42250"}});
    model.component("comp1").geom("geom1").feature("ic6").setAttribute("construction", "on");
    model.component("comp1").geom("geom1").create("ic7", "InterpolationCurve");
    model.component("comp1").geom("geom1").feature("ic7").label("ITER VV outer shell inside");
    model.component("comp1").geom("geom1").feature("ic7").set("type", "closed");
    model.component("comp1").geom("geom1").feature("ic7")
         .set("table", new String[][]{{"3.29240", "0.02970"}, 
         {"3.29240", "0.19407"}, 
         {"3.29240", "0.35912"}, 
         {"3.29240", "0.52627"}, 
         {"3.29240", "0.69692"}, 
         {"3.29240", "0.87251"}, 
         {"3.29240", "1.05464"}, 
         {"3.29240", "1.24520"}, 
         {"3.29240", "1.44634"}, 
         {"3.29240", "1.66071"}, 
         {"3.29240", "1.89143"}, 
         {"3.29239", "2.14251"}, 
         {"3.29240", "2.41893"}, 
         {"3.29242", "2.72721"}, 
         {"3.29231", "3.07635"}, 
         {"3.29267", "3.47704"}, 
         {"3.29998", "3.93723"}, 
         {"3.38650", "4.35524"}, 
         {"3.54906", "4.71103"}, 
         {"3.76958", "5.00932"}, 
         {"4.03587", "5.25022"}, 
         {"4.33698", "5.43212"}, 
         {"4.66375", "5.55214"}, 
         {"5.00540", "5.61580"}, 
         {"5.35308", "5.62940"}, 
         {"5.70010", "5.59212"}, 
         {"6.03974", "5.50519"}, 
         {"6.36565", "5.37251"}, 
         {"6.67519", "5.21799"}, 
         {"6.96807", "5.04989"}, 
         {"7.24398", "4.86908"}, 
         {"7.50284", "4.67734"}, 
         {"7.74470", "4.47625"}, 
         {"7.96980", "4.26732"}, 
         {"8.17849", "4.05192"}, 
         {"8.37118", "3.83116"}, 
         {"8.54829", "3.60610"}, 
         {"8.71029", "3.37760"}, 
         {"8.85774", "3.14648"}, 
         {"8.99125", "2.91351"}, 
         {"9.11132", "2.67922"}, 
         {"9.21848", "2.44407"}, 
         {"9.31323", "2.20848"}, 
         {"9.39612", "1.97277"}, 
         {"9.46759", "1.73722"}, 
         {"9.52803", "1.50200"}, 
         {"9.57794", "1.26722"}, 
         {"9.61701", "1.03283"}, 
         {"9.64254", "0.79853"}, 
         {"9.65304", "0.56462"}, 
         {"9.64864", "0.33209"}, 
         {"9.62953", "0.10195"}, 
         {"9.59615", "-0.12486"}, 
         {"9.54945", "-0.34761"}, 
         {"9.48963", "-0.56543"}, 
         {"9.41640", "-0.77737"}, 
         {"9.33310", "-0.98370"}, 
         {"9.24473", "-1.18568"}, 
         {"9.15534", "-1.38600"}, 
         {"9.06674", "-1.58699"}, 
         {"8.97737", "-1.78994"}, 
         {"8.88621", "-1.99638"}, 
         {"8.79280", "-2.20814"}, 
         {"8.69623", "-2.42710"}, 
         {"8.59550", "-2.65539"}, 
         {"8.48960", "-2.89561"}, 
         {"8.37695", "-3.15024"}, 
         {"8.25663", "-3.42400"}, 
         {"8.12554", "-3.71932"}, 
         {"7.97155", "-4.02181"}, 
         {"7.78446", "-4.31015"}, 
         {"7.56456", "-4.57764"}, 
         {"7.31505", "-4.82177"}, 
         {"7.03833", "-5.03818"}, 
         {"6.73761", "-5.22317"}, 
         {"6.41671", "-5.37384"}, 
         {"6.07973", "-5.48790"}, 
         {"5.73113", "-5.56314"}, 
         {"5.37540", "-5.59908"}, 
         {"5.01768", "-5.59285"}, 
         {"4.66640", "-5.52944"}, 
         {"4.33247", "-5.39986"}, 
         {"4.02567", "-5.20638"}, 
         {"3.75552", "-4.95217"}, 
         {"3.53383", "-4.63774"}, 
         {"3.37347", "-4.26285"}, 
         {"3.29620", "-3.81892"}, 
         {"3.29266", "-3.34440"}, 
         {"3.29231", "-2.93722"}, 
         {"3.29243", "-2.58307"}, 
         {"3.29239", "-2.27095"}, 
         {"3.29240", "-1.99144"}, 
         {"3.29240", "-1.73789"}, 
         {"3.29240", "-1.50521"}, 
         {"3.29240", "-1.28926"}, 
         {"3.29240", "-1.08681"}, 
         {"3.29240", "-0.89518"}, 
         {"3.29240", "-0.71234"}, 
         {"3.29240", "-0.53628"}, 
         {"3.29240", "-0.36500"}, 
         {"3.29240", "0.02970"}});
    model.component("comp1").geom("geom1").feature("ic7").setAttribute("construction", "on");
    model.component("comp1").geom("geom1").create("ic8", "InterpolationCurve");
    model.component("comp1").geom("geom1").feature("ic8").label("ITER VV outer shell outside");
    model.component("comp1").geom("geom1").feature("ic8").set("type", "closed");
    model.component("comp1").geom("geom1").feature("ic8")
         .set("table", new String[][]{{"3.23240", "0.42440"}, 
         {"3.23240", "0.59345"}, 
         {"3.23240", "0.76599"}, 
         {"3.23240", "0.94366"}, 
         {"3.23240", "1.12808"}, 
         {"3.23240", "1.32089"}, 
         {"3.23240", "1.52414"}, 
         {"3.23240", "1.74026"}, 
         {"3.23240", "1.97224"}, 
         {"3.23239", "2.22369"}, 
         {"3.23242", "2.49911"}, 
         {"3.23239", "2.80457"}, 
         {"3.23235", "3.14767"}, 
         {"3.23257", "3.53823"}, 
         {"3.24288", "3.97693"}, 
         {"3.32892", "4.37312"}, 
         {"3.48258", "4.71714"}, 
         {"3.69028", "5.01005"}, 
         {"3.94066", "5.25271"}, 
         {"4.22499", "5.44299"}, 
         {"4.53567", "5.57670"}, 
         {"4.86322", "5.65702"}, 
         {"5.19928", "5.68940"}, 
         {"5.53724", "5.67625"}, 
         {"5.87144", "5.61676"}, 
         {"6.19605", "5.51118"}, 
         {"6.50626", "5.37228"}, 
         {"6.80097", "5.21745"}, 
         {"7.07991", "5.05078"}, 
         {"7.34286", "4.87264"}, 
         {"7.58983", "4.68494"}, 
         {"7.82091", "4.48901"}, 
         {"8.03625", "4.28597"}, 
         {"8.23650", "4.07763"}, 
         {"8.42170", "3.86439"}, 
         {"8.59240", "3.64734"}, 
         {"8.74912", "3.42743"}, 
         {"8.89229", "3.20524"}, 
         {"9.02250", "2.98148"}, 
         {"9.14025", "2.75667"}, 
         {"9.24601", "2.53120"}, 
         {"9.34027", "2.30545"}, 
         {"9.42351", "2.07971"}, 
         {"9.49619", "1.85422"}, 
         {"9.55868", "1.62915"}, 
         {"9.61136", "1.40461"}, 
         {"9.65465", "1.18065"}, 
         {"9.68736", "0.95708"}, 
         {"9.70709", "0.73362"}, 
         {"9.71323", "0.51087"}, 
         {"9.70602", "0.28974"}, 
         {"9.68594", "0.07096"}, 
         {"9.65347", "-0.14482"}, 
         {"9.60910", "-0.35691"}, 
         {"9.55277", "-0.56452"}, 
         {"9.48424", "-0.76688"}, 
         {"9.40620", "-0.96415"}, 
         {"9.32278", "-1.15723"}, 
         {"9.23766", "-1.34832"}, 
         {"9.15315", "-1.53967"}, 
         {"9.06829", "-1.73250"}, 
         {"8.98196", "-1.92805"}, 
         {"8.89376", "-2.12791"}, 
         {"8.80303", "-2.33367"}, 
         {"8.70888", "-2.54703"}, 
         {"8.61048", "-2.77019"}, 
         {"8.50673", "-3.00533"}, 
         {"8.39620", "-3.25491"}, 
         {"8.27863", "-3.52455"}, 
         {"8.14853", "-3.81204"}, 
         {"7.99476", "-4.10196"}, 
         {"7.80978", "-4.37678"}, 
         {"7.59539", "-4.63311"}, 
         {"7.35370", "-4.86785"}, 
         {"7.08703", "-5.07758"}, 
         {"6.79806", "-5.25864"}, 
         {"6.49009", "-5.40862"}, 
         {"6.16665", "-5.52533"}, 
         {"5.83155", "-5.60694"}, 
         {"5.48885", "-5.65207"}, 
         {"5.14210", "-5.66048"}, 
         {"4.79861", "-5.62252"}, 
         {"4.46706", "-5.52606"}, 
         {"4.15584", "-5.37053"}, 
         {"3.87434", "-5.15751"}, 
         {"3.62921", "-4.89323"}, 
         {"3.43233", "-4.57438"}, 
         {"3.29392", "-4.20379"}, 
         {"3.23402", "-3.77332"}, 
         {"3.23270", "-3.32895"}, 
         {"3.23230", "-2.94442"}, 
         {"3.23243", "-2.60559"}, 
         {"3.23240", "-2.30377"}, 
         {"3.23239", "-2.03109"}, 
         {"3.23240", "-1.78190"}, 
         {"3.23240", "-1.55179"}, 
         {"3.23240", "-1.33709"}, 
         {"3.23240", "-1.13513"}, 
         {"3.23240", "-0.94348"}, 
         {"3.23240", "-0.75970"}, 
         {"3.23240", "0.42440"}});
    model.component("comp1").geom("geom1").create("c3", "Circle");
    model.component("comp1").geom("geom1").feature("c3").set("r", 0.4);
    model.component("comp1").geom("geom1").feature("c3").set("pos", new String[]{"rX0", "zX0"});
    model.component("comp1").geom("geom1").feature("c3").set("selresult", true);
    model.component("comp1").geom("geom1").feature("c3").set("selresultshow", false);
    model.component("comp1").geom("geom1").create("mcd1", "MeshControlDomains");
    model.component("comp1").geom("geom1").feature("mcd1").selection("input").set("fin(1)", 17);
    model.component("comp1").geom("geom1").nodeGroup().create("grp1");
    model.component("comp1").geom("geom1").nodeGroup("grp1").label("PF Coils");
    model.component("comp1").geom("geom1").nodeGroup("grp1").placeAfter(null);
    model.component("comp1").geom("geom1").nodeGroup("grp1").add("r1");
    model.component("comp1").geom("geom1").nodeGroup("grp1").add("r2");
    model.component("comp1").geom("geom1").nodeGroup("grp1").add("r3");
    model.component("comp1").geom("geom1").nodeGroup("grp1").add("r4");
    model.component("comp1").geom("geom1").nodeGroup("grp1").add("r5");
    model.component("comp1").geom("geom1").nodeGroup("grp1").add("r6");
    model.component("comp1").geom("geom1").nodeGroup().create("grp2");
    model.component("comp1").geom("geom1").nodeGroup("grp2").label("CS Coils");
    model.component("comp1").geom("geom1").nodeGroup("grp2").placeAfter(null);
    model.component("comp1").geom("geom1").nodeGroup("grp2").add("r7");
    model.component("comp1").geom("geom1").nodeGroup("grp2").add("r8");
    model.component("comp1").geom("geom1").nodeGroup("grp2").add("r9");
    model.component("comp1").geom("geom1").nodeGroup("grp2").add("r10");
    model.component("comp1").geom("geom1").nodeGroup("grp2").add("r11");
    model.component("comp1").geom("geom1").nodeGroup("grp2").add("r12");
    model.component("comp1").geom("geom1").nodeGroup().create("grp4");
    model.component("comp1").geom("geom1").nodeGroup("grp4").label("Inner Volume");
    model.component("comp1").geom("geom1").nodeGroup("grp4").placeAfter("c2");
    model.component("comp1").geom("geom1").nodeGroup("grp4").add("ic1");
    model.component("comp1").geom("geom1").nodeGroup("grp4").add("ic2");
    model.component("comp1").geom("geom1").nodeGroup("grp4").add("ic3");
    model.component("comp1").geom("geom1").nodeGroup("grp4").add("ic4");
    model.component("comp1").geom("geom1").nodeGroup("grp4").add("ls1");
    model.component("comp1").geom("geom1").nodeGroup("grp4").add("ls2");
    model.component("comp1").geom("geom1").nodeGroup("grp4").add("ls3");
    model.component("comp1").geom("geom1").nodeGroup("grp4").add("ls4");
    model.component("comp1").geom("geom1").nodeGroup().create("grp5");
    model.component("comp1").geom("geom1").nodeGroup("grp5").label("ITER VV");
    model.component("comp1").geom("geom1").nodeGroup("grp5").placeAfter("c2");
    model.component("comp1").geom("geom1").nodeGroup("grp5").add("ic5");
    model.component("comp1").geom("geom1").nodeGroup("grp5").add("ic6");
    model.component("comp1").geom("geom1").nodeGroup("grp5").add("ic7");
    model.component("comp1").geom("geom1").nodeGroup("grp5").add("ic8");
    model.component("comp1").geom("geom1").run();

    model.component("comp1").selection().create("sel1", "Explicit");
    model.component("comp1").selection("sel1").set(12);
    model.component("comp1").selection().create("sel2", "Explicit");
    model.component("comp1").selection("sel2").geom("geom1", 1);
    model.component("comp1").selection("sel2").set(30, 31, 34, 35, 60, 61, 62, 63);
    model.component("comp1").selection("sel1").label("dom_in");
    model.component("comp1").selection("sel2").label("bnd_wall");

    model.component("comp1").variable().create("var1");
    model.component("comp1").variable("var1")
         .set("chiX", "(r>rX0-dXr)*(r<rX0+dXr)*(z>zX0-dXz)*(z<zX0+dXz)", "\u0411\u043e\u043a\u0441 \u043f\u043e\u0438\u0441\u043a\u0430 X-\u0442\u043e\u0447\u043a\u0438");
    model.component("comp1").variable("var1")
         .set("wX", "chiX*exp(-(mf.Br^2 + mf.Bz^2)/(2*sigB^2))", "\u0412\u0435\u0441 \u043f\u043e\u0438\u0441\u043a\u0430 X-\u0442\u043e\u0447\u043a\u0438");
    model.component("comp1").variable("var1")
         .set("SW", "intop_in(wX/(2*pi*r))", "\u041d\u043e\u0440\u043c\u0438\u0440\u043e\u0432\u043a\u0430 \u0432\u0435\u0441\u0430 X-\u0442\u043e\u0447\u043a\u0438");
    model.component("comp1").variable("var1")
         .set("psi_X", "intop_in(mf.Psi*wX/(2*pi*r))/(SW+1e-9[m^2])", "\u03c8 \u0432 X-\u0442\u043e\u0447\u043a\u0435 (= \u03c8_b)");
    model.component("comp1").variable("var1")
         .set("r_X", "intop_in(r*wX/(2*pi*r))/(SW+1e-9[m^2])", "\u041a\u043e\u043e\u0440\u0434\u0438\u043d\u0430\u0442\u044b X-\u0442\u043e\u0447\u043a\u0438");
    model.component("comp1").variable("var1")
         .set("z_X", "intop_in(z*wX/(2*pi*r))/(SW+1e-9[m^2])", "\u041a\u043e\u043e\u0440\u0434\u0438\u043d\u0430\u0442\u044b X-\u0442\u043e\u0447\u043a\u0438");

    model.view().create("view2", 3);
    model.view().create("view3", 3);

    model.component("comp1").material().create("mat1", "Common");
    model.component("comp1").material().create("mat2", "Common");
    model.component("comp1").material("mat2").selection().set(3, 4, 5, 6, 7, 8, 9, 10, 13, 14, 15, 16);
    model.component("comp1").material("mat2").propertyGroup()
         .create("Enu", "Enu", "Young's modulus and Poisson's ratio");
    model.component("comp1").material("mat2").propertyGroup().create("linzRes", "linzRes", "Linearized resistivity");

    model.component("comp1").cpl().create("intop1", "Integration");
    model.component("comp1").cpl("intop1").selection().named("sel1");

    model.component("comp1").coordSystem().create("ie1", "InfiniteElement");
    model.component("comp1").coordSystem("ie1").selection().set(1);

    model.component("comp1").physics().create("mf", "InductionCurrents", "geom1");
    model.component("comp1").physics("mf").create("coil1", "Coil", 2);
    model.component("comp1").physics("mf").feature("coil1").selection().set(9);
    model.component("comp1").physics("mf").feature("coil1").featureInfo().create("information");
    model.component("comp1").physics("mf").create("coil2", "Coil", 2);
    model.component("comp1").physics("mf").feature("coil2").selection().set(13);
    model.component("comp1").physics("mf").feature("coil2").featureInfo().create("information");
    model.component("comp1").physics("mf").create("coil3", "Coil", 2);
    model.component("comp1").physics("mf").feature("coil3").selection().set(16);
    model.component("comp1").physics("mf").feature("coil3").featureInfo().create("information");
    model.component("comp1").physics("mf").create("coil4", "Coil", 2);
    model.component("comp1").physics("mf").feature("coil4").selection().set(15);
    model.component("comp1").physics("mf").feature("coil4").featureInfo().create("information");
    model.component("comp1").physics("mf").create("coil5", "Coil", 2);
    model.component("comp1").physics("mf").feature("coil5").selection().set(14);
    model.component("comp1").physics("mf").feature("coil5").featureInfo().create("information");
    model.component("comp1").physics("mf").create("coil6", "Coil", 2);
    model.component("comp1").physics("mf").feature("coil6").selection().set(10);
    model.component("comp1").physics("mf").feature("coil6").featureInfo().create("information");
    model.component("comp1").physics("mf").create("coil7", "Coil", 2);
    model.component("comp1").physics("mf").feature("coil7").selection().set(8);
    model.component("comp1").physics("mf").feature("coil7").featureInfo().create("information");
    model.component("comp1").physics("mf").create("coil8", "Coil", 2);
    model.component("comp1").physics("mf").feature("coil8").selection().set(7);
    model.component("comp1").physics("mf").feature("coil8").featureInfo().create("information");
    model.component("comp1").physics("mf").create("coil9", "Coil", 2);
    model.component("comp1").physics("mf").feature("coil9").selection().set(6);
    model.component("comp1").physics("mf").feature("coil9").featureInfo().create("information");
    model.component("comp1").physics("mf").create("coil10", "Coil", 2);
    model.component("comp1").physics("mf").feature("coil10").selection().set(5);
    model.component("comp1").physics("mf").feature("coil10").featureInfo().create("information");
    model.component("comp1").physics("mf").create("coil11", "Coil", 2);
    model.component("comp1").physics("mf").feature("coil11").selection().set(4);
    model.component("comp1").physics("mf").feature("coil11").featureInfo().create("information");
    model.component("comp1").physics("mf").create("coil12", "Coil", 2);
    model.component("comp1").physics("mf").feature("coil12").selection().set(3);
    model.component("comp1").physics("mf").feature("coil12").featureInfo().create("information");
    model.component("comp1").physics("mf").create("ecd2", "ExternalCurrentDensity", 2);
    model.component("comp1").physics("mf").feature("ecd2").selection().named("sel1");

    model.component("comp1").mesh("mesh1").create("size1", "Size");
    model.component("comp1").mesh("mesh1").create("size2", "Size");
    model.component("comp1").mesh("mesh1").create("size3", "Size");
    model.component("comp1").mesh("mesh1").create("dis1", "Distribution");
    model.component("comp1").mesh("mesh1").create("ftri1", "FreeTri");
    model.component("comp1").mesh("mesh1").create("map1", "Map");
    model.component("comp1").mesh("mesh1").feature("size1").selection().geom("geom1", 2);
    model.component("comp1").mesh("mesh1").feature("size1").selection().set(11, 12);
    model.component("comp1").mesh("mesh1").feature("size2").selection().geom("geom1", 2);
    model.component("comp1").mesh("mesh1").feature("size2").selection().set(18);
    model.component("comp1").mesh("mesh1").feature("size3").selection().geom("geom1", 2);
    model.component("comp1").mesh("mesh1").feature("size3").selection().set(3, 4, 5, 6, 7, 8, 9, 10, 13, 14, 15, 16);
    model.component("comp1").mesh("mesh1").feature("dis1").selection().set(1, 4);
    model.component("comp1").mesh("mesh1").feature("ftri1").selection().geom("geom1", 2);
    model.component("comp1").mesh("mesh1").feature("ftri1").selection()
         .set(2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18);
    model.component("comp1").mesh("mesh1").feature("map1").selection().geom("geom1", 2);
    model.component("comp1").mesh("mesh1").feature("map1").selection().set(1);

    model.result().table("evl2").label("Evaluation 2D");
    model.result().table("evl2").comments("Interactive 2D values");
    model.result().table("tbl1").comments("Volume Integration 1");
    model.result().table("tbl2").label("Table 2");
    model.result().table("tbl2").comments("Volume Integration 1");
    model.result().table("tbl3").comments("Surface Integration 1");
    model.result().table("tbl4").comments("Volume Integration 2");
    model.result().table("tbl5").comments("Surface Integration 2");
    model.result().table("tbl6").comments("Global Evaluation 1");
    model.result().table("tbl7").comments("Global Evaluation 1");
    model.result().table("tbl8").comments("Global Evaluation 1");

    model.component("comp1").view("view1").axis().set("xmin", -6.252397060394287);
    model.component("comp1").view("view1").axis().set("xmax", 20.125991821289062);
    model.component("comp1").view("view1").axis().set("ymin", -5.337596893310547);
    model.component("comp1").view("view1").axis().set("ymax", 5.469860076904297);

    model.component("comp1").material("mat1").label("Perfect vacuum");
    model.component("comp1").material("mat1").propertyGroup("def").set("density", "");
    model.component("comp1").material("mat1").propertyGroup("def").set("relpermeability", "");
    model.component("comp1").material("mat1").propertyGroup("def").set("relpermittivity", "");
    model.component("comp1").material("mat1").propertyGroup("def").set("electricconductivity", "");
    model.component("comp1").material("mat1").propertyGroup("def").set("density", "0[kg/m^3]");
    model.component("comp1").material("mat1").propertyGroup("def")
         .set("relpermeability", new String[]{"1", "0", "0", "0", "1", "0", "0", "0", "1"});
    model.component("comp1").material("mat1").propertyGroup("def")
         .set("relpermittivity", new String[]{"1", "0", "0", "0", "1", "0", "0", "0", "1"});
    model.component("comp1").material("mat1").propertyGroup("def")
         .set("electricconductivity", new String[]{"0[S/m]", "0", "0", "0", "0[S/m]", "0", "0", "0", "0[S/m]"});
    model.component("comp1").material("mat2").label("Copper");
    model.component("comp1").material("mat2").set("family", "copper");
    model.component("comp1").material("mat2").propertyGroup("def")
         .set("relpermeability", new String[]{"1", "0", "0", "0", "1", "0", "0", "0", "1"});
    model.component("comp1").material("mat2").propertyGroup("def")
         .set("electricconductivity", new String[]{"5.998e7[S/m]", "0", "0", "0", "5.998e7[S/m]", "0", "0", "0", "5.998e7[S/m]"});
    model.component("comp1").material("mat2").propertyGroup("def")
         .set("thermalexpansioncoefficient", new String[]{"17e-6[1/K]", "0", "0", "0", "17e-6[1/K]", "0", "0", "0", "17e-6[1/K]"});
    model.component("comp1").material("mat2").propertyGroup("def").set("heatcapacity", "385[J/(kg*K)]");
    model.component("comp1").material("mat2").propertyGroup("def")
         .set("relpermittivity", new String[]{"1", "0", "0", "0", "1", "0", "0", "0", "1"});
    model.component("comp1").material("mat2").propertyGroup("def").set("density", "8960[kg/m^3]");
    model.component("comp1").material("mat2").propertyGroup("def")
         .set("thermalconductivity", new String[]{"400[W/(m*K)]", "0", "0", "0", "400[W/(m*K)]", "0", "0", "0", "400[W/(m*K)]"});
    model.component("comp1").material("mat2").propertyGroup("Enu").set("E", "110[GPa]");
    model.component("comp1").material("mat2").propertyGroup("Enu").set("nu", "0.35");
    model.component("comp1").material("mat2").propertyGroup("linzRes").set("rho0", "1.72e-8[ohm*m]");
    model.component("comp1").material("mat2").propertyGroup("linzRes").set("alpha", "0.0039[1/K]");
    model.component("comp1").material("mat2").propertyGroup("linzRes").set("Tref", "298[K]");
    model.component("comp1").material("mat2").propertyGroup("linzRes").addInput("temperature");

    model.component("comp1").cpl("intop1").set("opname", "intop_in");
    model.component("comp1").cpl("intop1").set("axisym", true);

    model.component("comp1").physics("mf").prop("components").set("components", "threecomponent");
    model.component("comp1").physics("mf").feature("coil1").set("ConductorModel", "Multi");
    model.component("comp1").physics("mf").feature("coil1").set("CoilName", "RPF1");
    model.component("comp1").physics("mf").feature("coil1").set("ICoil", "PF1_I/PF1_coil_n_turns");
    model.component("comp1").physics("mf").feature("coil1").set("N", "PF1_coil_n_turns");
    model.component("comp1").physics("mf").feature("coil1").set("AreaFrom", "UserDefined");
    model.component("comp1").physics("mf").feature("coil1").set("FillingFactor", 0.5);
    model.component("comp1").physics("mf").feature("coil1").set("coilWindArea", "1e-6[m^2]");
    model.component("comp1").physics("mf").feature("coil1").set("AllowAllMaterialModelsInCoil", true);
    model.component("comp1").physics("mf").feature("coil1").set("HarmonicLoss", false);
    model.component("comp1").physics("mf").feature("coil1").label("RPF 1");
    model.component("comp1").physics("mf").feature("coil1").featureInfo("information").label("Migrated Feature");
    model.component("comp1").physics("mf").feature("coil2").set("ConductorModel", "Multi");
    model.component("comp1").physics("mf").feature("coil2").set("CoilName", "RPF2");
    model.component("comp1").physics("mf").feature("coil2").set("ICoil", "PF2_I/PF2_coil_n_turns");
    model.component("comp1").physics("mf").feature("coil2").set("N", "PF2_coil_n_turns");
    model.component("comp1").physics("mf").feature("coil2").set("AreaFrom", "UserDefined");
    model.component("comp1").physics("mf").feature("coil2").set("FillingFactor", 0.5);
    model.component("comp1").physics("mf").feature("coil2").set("coilWindArea", "1e-6[m^2]");
    model.component("comp1").physics("mf").feature("coil2").set("AllowAllMaterialModelsInCoil", true);
    model.component("comp1").physics("mf").feature("coil2").set("HarmonicLoss", false);
    model.component("comp1").physics("mf").feature("coil2").label("RPF 2");
    model.component("comp1").physics("mf").feature("coil2").featureInfo("information").label("Migrated Feature");
    model.component("comp1").physics("mf").feature("coil3").set("ConductorModel", "Multi");
    model.component("comp1").physics("mf").feature("coil3").set("CoilName", "RPF3");
    model.component("comp1").physics("mf").feature("coil3").set("ICoil", "PF3_I/PF3_coil_n_turns");
    model.component("comp1").physics("mf").feature("coil3").set("N", "PF3_coil_n_turns");
    model.component("comp1").physics("mf").feature("coil3").set("AreaFrom", "UserDefined");
    model.component("comp1").physics("mf").feature("coil3").set("FillingFactor", 0.5);
    model.component("comp1").physics("mf").feature("coil3").set("coilWindArea", "1e-6[m^2]");
    model.component("comp1").physics("mf").feature("coil3").set("AllowAllMaterialModelsInCoil", true);
    model.component("comp1").physics("mf").feature("coil3").set("HarmonicLoss", false);
    model.component("comp1").physics("mf").feature("coil3").label("RPF 3");
    model.component("comp1").physics("mf").feature("coil3").featureInfo("information").label("Migrated Feature");
    model.component("comp1").physics("mf").feature("coil4").set("ConductorModel", "Multi");
    model.component("comp1").physics("mf").feature("coil4").set("CoilName", "RPF4");
    model.component("comp1").physics("mf").feature("coil4").set("ICoil", "PF4_I/PF4_coil_n_turns");
    model.component("comp1").physics("mf").feature("coil4").set("N", "PF4_coil_n_turns");
    model.component("comp1").physics("mf").feature("coil4").set("AreaFrom", "UserDefined");
    model.component("comp1").physics("mf").feature("coil4").set("FillingFactor", 0.5);
    model.component("comp1").physics("mf").feature("coil4").set("coilWindArea", "1e-6[m^2]");
    model.component("comp1").physics("mf").feature("coil4").set("AllowAllMaterialModelsInCoil", true);
    model.component("comp1").physics("mf").feature("coil4").set("HarmonicLoss", false);
    model.component("comp1").physics("mf").feature("coil4").label("RPF 4");
    model.component("comp1").physics("mf").feature("coil4").featureInfo("information").label("Migrated Feature");
    model.component("comp1").physics("mf").feature("coil5").set("ConductorModel", "Multi");
    model.component("comp1").physics("mf").feature("coil5").set("CoilName", "RPF5");
    model.component("comp1").physics("mf").feature("coil5").set("ICoil", "PF5_I/PF5_coil_n_turns");
    model.component("comp1").physics("mf").feature("coil5").set("N", "PF5_coil_n_turns");
    model.component("comp1").physics("mf").feature("coil5").set("AreaFrom", "UserDefined");
    model.component("comp1").physics("mf").feature("coil5").set("FillingFactor", 0.5);
    model.component("comp1").physics("mf").feature("coil5").set("coilWindArea", "1e-6[m^2]");
    model.component("comp1").physics("mf").feature("coil5").set("AllowAllMaterialModelsInCoil", true);
    model.component("comp1").physics("mf").feature("coil5").set("HarmonicLoss", false);
    model.component("comp1").physics("mf").feature("coil5").label("RPF 5");
    model.component("comp1").physics("mf").feature("coil5").featureInfo("information").label("Migrated Feature");
    model.component("comp1").physics("mf").feature("coil6").set("ConductorModel", "Multi");
    model.component("comp1").physics("mf").feature("coil6").set("CoilName", "RPF6");
    model.component("comp1").physics("mf").feature("coil6").set("ICoil", "PF6_I/PF6_coil_n_turns");
    model.component("comp1").physics("mf").feature("coil6").set("N", "PF6_coil_n_turns");

    return model;
  }

  public static Model run3(Model model) {
    model.component("comp1").physics("mf").feature("coil6").set("AreaFrom", "UserDefined");
    model.component("comp1").physics("mf").feature("coil6").set("FillingFactor", 0.5);
    model.component("comp1").physics("mf").feature("coil6").set("coilWindArea", "1e-6[m^2]");
    model.component("comp1").physics("mf").feature("coil6").set("AllowAllMaterialModelsInCoil", true);
    model.component("comp1").physics("mf").feature("coil6").set("HarmonicLoss", false);
    model.component("comp1").physics("mf").feature("coil6").label("RPF 6");
    model.component("comp1").physics("mf").feature("coil6").featureInfo("information").label("Migrated Feature");
    model.component("comp1").physics("mf").feature("coil7").set("ConductorModel", "Multi");
    model.component("comp1").physics("mf").feature("coil7").set("CoilName", "CS3U");
    model.component("comp1").physics("mf").feature("coil7").set("ICoil", "CS3U_I/CS_coil_n_turns");
    model.component("comp1").physics("mf").feature("coil7").set("N", "CS_coil_n_turns");
    model.component("comp1").physics("mf").feature("coil7").set("AreaFrom", "UserDefined");
    model.component("comp1").physics("mf").feature("coil7").set("FillingFactor", 0.5);
    model.component("comp1").physics("mf").feature("coil7").set("coilWindArea", "1e-6[m^2]");
    model.component("comp1").physics("mf").feature("coil7").set("AllowAllMaterialModelsInCoil", true);
    model.component("comp1").physics("mf").feature("coil7").set("HarmonicLoss", false);
    model.component("comp1").physics("mf").feature("coil7").label("CS 3U");
    model.component("comp1").physics("mf").feature("coil7").featureInfo("information").label("Migrated Feature");
    model.component("comp1").physics("mf").feature("coil8").set("ConductorModel", "Multi");
    model.component("comp1").physics("mf").feature("coil8").set("CoilName", "CS2U");
    model.component("comp1").physics("mf").feature("coil8").set("ICoil", "CS2U_I/CS_coil_n_turns");
    model.component("comp1").physics("mf").feature("coil8").set("N", "CS_coil_n_turns");
    model.component("comp1").physics("mf").feature("coil8").set("AreaFrom", "UserDefined");
    model.component("comp1").physics("mf").feature("coil8").set("FillingFactor", 0.5);
    model.component("comp1").physics("mf").feature("coil8").set("coilWindArea", "1e-6[m^2]");
    model.component("comp1").physics("mf").feature("coil8").set("AllowAllMaterialModelsInCoil", true);
    model.component("comp1").physics("mf").feature("coil8").set("HarmonicLoss", false);
    model.component("comp1").physics("mf").feature("coil8").label("CS 2U");
    model.component("comp1").physics("mf").feature("coil8").featureInfo("information").label("Migrated Feature");
    model.component("comp1").physics("mf").feature("coil9").set("ConductorModel", "Multi");
    model.component("comp1").physics("mf").feature("coil9").set("CoilName", "CS1U");
    model.component("comp1").physics("mf").feature("coil9").set("ICoil", "CS1U_I/CS_coil_n_turns");
    model.component("comp1").physics("mf").feature("coil9").set("N", "CS_coil_n_turns");
    model.component("comp1").physics("mf").feature("coil9").set("AreaFrom", "UserDefined");
    model.component("comp1").physics("mf").feature("coil9").set("FillingFactor", 0.5);
    model.component("comp1").physics("mf").feature("coil9").set("coilWindArea", "1e-6[m^2]");
    model.component("comp1").physics("mf").feature("coil9").set("AllowAllMaterialModelsInCoil", true);
    model.component("comp1").physics("mf").feature("coil9").set("HarmonicLoss", false);
    model.component("comp1").physics("mf").feature("coil9").label("CS 1U");
    model.component("comp1").physics("mf").feature("coil9").featureInfo("information").label("Migrated Feature");
    model.component("comp1").physics("mf").feature("coil10").set("ConductorModel", "Multi");
    model.component("comp1").physics("mf").feature("coil10").set("CoilName", "CS1L");
    model.component("comp1").physics("mf").feature("coil10").set("ICoil", "CS1L_I/CS_coil_n_turns");
    model.component("comp1").physics("mf").feature("coil10").set("N", "CS_coil_n_turns");
    model.component("comp1").physics("mf").feature("coil10").set("AreaFrom", "UserDefined");
    model.component("comp1").physics("mf").feature("coil10").set("FillingFactor", 0.5);
    model.component("comp1").physics("mf").feature("coil10").set("coilWindArea", "1e-6[m^2]");
    model.component("comp1").physics("mf").feature("coil10").set("AllowAllMaterialModelsInCoil", true);
    model.component("comp1").physics("mf").feature("coil10").set("HarmonicLoss", false);
    model.component("comp1").physics("mf").feature("coil10").label("CS 1L");
    model.component("comp1").physics("mf").feature("coil10").featureInfo("information").label("Migrated Feature");
    model.component("comp1").physics("mf").feature("coil11").set("ConductorModel", "Multi");
    model.component("comp1").physics("mf").feature("coil11").set("CoilName", "CS2L");
    model.component("comp1").physics("mf").feature("coil11").set("ICoil", "CS2L_I/CS_coil_n_turns");
    model.component("comp1").physics("mf").feature("coil11").set("N", "CS_coil_n_turns");
    model.component("comp1").physics("mf").feature("coil11").set("AreaFrom", "UserDefined");
    model.component("comp1").physics("mf").feature("coil11").set("FillingFactor", 0.5);
    model.component("comp1").physics("mf").feature("coil11").set("coilWindArea", "1e-6[m^2]");
    model.component("comp1").physics("mf").feature("coil11").set("AllowAllMaterialModelsInCoil", true);
    model.component("comp1").physics("mf").feature("coil11").set("HarmonicLoss", false);
    model.component("comp1").physics("mf").feature("coil11").label("CS 2L");
    model.component("comp1").physics("mf").feature("coil11").featureInfo("information").label("Migrated Feature");
    model.component("comp1").physics("mf").feature("coil12").set("ConductorModel", "Multi");
    model.component("comp1").physics("mf").feature("coil12").set("CoilName", "CS3L");
    model.component("comp1").physics("mf").feature("coil12").set("ICoil", "CS3L_I/CS_coil_n_turns");
    model.component("comp1").physics("mf").feature("coil12").set("N", "CS_coil_n_turns");
    model.component("comp1").physics("mf").feature("coil12").set("AreaFrom", "UserDefined");
    model.component("comp1").physics("mf").feature("coil12").set("FillingFactor", 0.5);
    model.component("comp1").physics("mf").feature("coil12").set("coilWindArea", "1e-6[m^2]");
    model.component("comp1").physics("mf").feature("coil12").set("AllowAllMaterialModelsInCoil", true);
    model.component("comp1").physics("mf").feature("coil12").set("HarmonicLoss", false);
    model.component("comp1").physics("mf").feature("coil12").label("CS 3L");
    model.component("comp1").physics("mf").feature("coil12").featureInfo("information").label("Migrated Feature");
    model.component("comp1").physics("mf").feature("ecd2")
         .set("Je", new String[][]{{"0"}, {"(plasma_I_ref*(n0+1)/(pi*kap*ap^2))*max(1-(((r-plasma_r_ref)/ap)^2 + ((z-plasma_z_ref)/(kap*ap))^2),0)^n0"}, {"0"}});
    model.component("comp1").physics("mf").feature("ecd2").label("External Current Density G-S");

    model.component("comp1").mesh("mesh1").feature("size").set("hauto", 1);
    model.component("comp1").mesh("mesh1").feature("size1").set("hauto", 1);
    model.component("comp1").mesh("mesh1").feature("size1").set("custom", "on");
    model.component("comp1").mesh("mesh1").feature("size1").set("hmax", 0.1);
    model.component("comp1").mesh("mesh1").feature("size1").set("hmaxactive", true);
    model.component("comp1").mesh("mesh1").feature("size1").set("hmin", "0.0001");
    model.component("comp1").mesh("mesh1").feature("size1").set("hminactive", true);
    model.component("comp1").mesh("mesh1").feature("size2").set("hauto", 1);
    model.component("comp1").mesh("mesh1").feature("size2").set("custom", "on");
    model.component("comp1").mesh("mesh1").feature("size2").set("hmax", 0.02);
    model.component("comp1").mesh("mesh1").feature("size2").set("hmaxactive", true);
    model.component("comp1").mesh("mesh1").feature("size2").set("hmin", "0.0001");
    model.component("comp1").mesh("mesh1").feature("size2").set("hminactive", true);
    model.component("comp1").mesh("mesh1").feature("size2").set("hgrad", 1.025);
    model.component("comp1").mesh("mesh1").feature("size2").set("hgradactive", true);
    model.component("comp1").mesh("mesh1").feature("size3").set("hauto", 1);
    model.component("comp1").mesh("mesh1").feature("size3").set("custom", "on");
    model.component("comp1").mesh("mesh1").feature("size3").set("hmax", 0.1);
    model.component("comp1").mesh("mesh1").feature("size3").set("hmaxactive", true);
    model.component("comp1").mesh("mesh1").feature("size3").set("hmin", "0.0001");
    model.component("comp1").mesh("mesh1").feature("size3").set("hminactive", true);
    model.component("comp1").mesh("mesh1").feature("dis1").set("type", "predefined");
    model.component("comp1").mesh("mesh1").feature("map1").set("adjustedgdistr", true);
    model.component("comp1").mesh("mesh1").run();

    model.study().create("std1");
    model.study("std1").create("ccc", "CoilCurrentCalculation");
    model.study("std1").create("stat", "Stationary");
    model.study().create("std2");
    model.study("std2").create("ccc", "CoilCurrentCalculation");
    model.study("std2").create("stat", "Stationary");

    model.sol().create("sol1");
    model.sol("sol1").attach("std1");
    model.sol("sol1").create("st1", "StudyStep");
    model.sol("sol1").create("v1", "Variables");
    model.sol("sol1").create("s1", "Stationary");
    model.sol("sol1").create("su1", "StoreSolution");
    model.sol("sol1").create("st2", "StudyStep");
    model.sol("sol1").create("v2", "Variables");
    model.sol("sol1").create("s2", "Stationary");
    model.sol("sol1").feature("s2").create("fc1", "FullyCoupled");
    model.sol("sol1").feature("s2").create("i1", "Iterative");
    model.sol("sol1").feature("s2").feature("i1").create("asamg1", "AuxiliarySpaceAMG");
    model.sol("sol1").feature("s2").feature().remove("fcDef");
    model.sol().create("sol3");
    model.sol("sol3").attach("std2");
    model.sol("sol3").create("su1", "StoreSolution");

    model.result().dataset().create("dset7", "Solution");
    model.result().dataset().create("dset8", "Solution");
    model.result().dataset().create("dset9", "Solution");
    model.result().dataset().create("dset10", "Solution");
    model.result().dataset().create("rev1", "Revolve2D");
    model.result().dataset("dset8").set("solution", "sol2");
    model.result().dataset("dset9").set("solution", "sol3");
    model.result().dataset("dset10").set("solution", "sol4");
    model.result().dataset("rev1").set("data", "dset9");
    model.result().dataset().remove("dset1");
    model.result().dataset().remove("dset2");
    model.result().dataset().remove("dset3");
    model.result().dataset().remove("dset4");
    model.result().numerical().create("gev1", "EvalGlobal");
    model.result().create("pg5", "PlotGroup2D");
    model.result().create("pg4", "PlotGroup2D");
    model.result().create("pg6", "PlotGroup2D");
    model.result("pg5").create("surf1", "Surface");
    model.result("pg5").create("con3", "Contour");
    model.result("pg5").create("con2", "Contour");
    model.result("pg5").feature("surf1").set("expr", "mf.Psi");
    model.result("pg5").feature("con3").set("expr", "mf.Psi*(mf.Psi>psi_X+0.01)");
    model.result("pg5").feature("con3").create("sel1", "Selection");
    model.result("pg5").feature("con3").feature("sel1").selection().named("sel1");
    model.result("pg5").feature("con2").set("expr", "mf.Psi");
    model.result("pg5").feature("con2").create("sel1", "Selection");
    model.result("pg5").feature("con2").feature("sel1").selection().named("sel1");
    model.result("pg4").create("surf1", "Surface");
    model.result("pg4").create("con3", "Contour");
    model.result("pg4").create("con2", "Contour");
    model.result("pg4").feature("surf1").set("expr", "mf.normJ");
    model.result("pg4").feature("con3").set("expr", "mf.normJ");
    model.result("pg4").feature("con3").create("sel1", "Selection");
    model.result("pg4").feature("con3").feature("sel1").selection().set(12);
    model.result("pg4").feature("con2").set("expr", "mf.Psi");
    model.result("pg4").feature("con2").create("sel1", "Selection");
    model.result("pg4").feature("con2").feature("sel1").selection().named("sel1");
    model.result("pg6").set("data", "dset9");
    model.result("pg6").create("surf1", "Surface");
    model.result("pg6").create("con3", "Contour");
    model.result("pg6").create("con2", "Contour");
    model.result("pg6").feature("surf1").set("expr", "mf.Psi");
    model.result("pg6").feature("con3").set("expr", "mf.Psi*(mf.Psi>psi_X+0.01)");
    model.result("pg6").feature("con3").create("sel1", "Selection");
    model.result("pg6").feature("con3").feature("sel1").selection().named("sel1");
    model.result("pg6").feature("con2").set("expr", "mf.Psi");
    model.result("pg6").feature("con2").create("sel1", "Selection");
    model.result("pg6").feature("con2").feature("sel1").selection().named("sel1");

    model.nodeGroup().create("grp1", "Physics", "mf");
    model.nodeGroup("grp1").placeAfter("init1");
    model.nodeGroup().create("grp2", "Physics", "mf");
    model.nodeGroup("grp2").placeAfter("init1");

    model.study("std2").feature("stat").set("useparam", true);
    model.study("std2").feature("stat").set("pname", new String[]{"PF5_I", "PF6_I"});
    model.study("std2").feature("stat")
         .set("plistarr", new String[]{"{-7.04,-7.29,-7.54,-7.79,-8.04}", "{16.2,16.7,17.2,17.7,18.2}"});
    model.study("std2").feature("stat").set("punit", new String[]{"MA", "MA"});
    model.study("std2").feature("stat").set("pcontinuationmode", "manual");
    model.study("std2").feature("stat").set("pcontinuation", "PF5_I");

    model.sol("sol1").feature("st1").label("Compile Equations: Coil Geometry Analysis");
    model.sol("sol1").feature("v1").label("Dependent Variables 1.1");
    model.sol("sol1").feature("s1").label("Stationary Solver 1.1");
    model.sol("sol1").feature("s1").set("probesel", "none");
    model.sol("sol1").feature("s1").feature("dDef").label("Direct 1");
    model.sol("sol1").feature("s1").feature("fcDef").label("Fully Coupled 1");
    model.sol("sol1").feature("s1").feature("aDef").label("Advanced 1");
    model.sol("sol1").feature("su1").label("Solution Store 1.1");
    model.sol("sol1").feature("st2").label("Compile Equations: Stationary");
    model.sol("sol1").feature("st2").set("studystep", "stat");
    model.sol("sol1").feature("v2").label("Dependent Variables 2.1");
    model.sol("sol1").feature("v2").set("initmethod", "sol");
    model.sol("sol1").feature("v2").set("initsol", "sol1");
    model.sol("sol1").feature("v2").set("solnum", "auto");
    model.sol("sol1").feature("v2").set("notsolmethod", "sol");
    model.sol("sol1").feature("v2").set("notsol", "sol1");
    model.sol("sol1").feature("v2").set("notsolnum", "auto");
    model.sol("sol1").feature("s2").label("Stationary Solver 2.1");
    model.sol("sol1").feature("s2").feature("dDef").label("Direct 1");
    model.sol("sol1").feature("s2").feature("aDef").label("Advanced 1");
    model.sol("sol1").feature("s2").feature("fc1").label("Fully Coupled 1.1");
    model.sol("sol1").feature("s2").feature("i1").label("Iterative 1.1");
    model.sol("sol1").feature("s2").feature("i1").set("linsolver", "fgmres");
    model.sol("sol1").feature("s2").feature("i1").set("nlinnormuse", true);
    model.sol("sol1").feature("s2").feature("i1").feature("ilDef").label("Incomplete LU 1");
    model.sol("sol1").feature("s2").feature("i1").feature("asamg1").label("Auxiliary-Space AMG 1.1");
    model.sol("sol1").feature("s2").feature("i1").feature("asamg1").set("prelowerorder", "sor");
    model.sol("sol1").feature("s2").feature("i1").feature("asamg1").set("postlowerorder", "sor");
    model.sol("sol1").feature("s2").feature("i1").feature("asamg1").feature("pr").label("AMG Presmoother 1");
    model.sol("sol1").feature("s2").feature("i1").feature("asamg1").feature("pr").feature("soDef").label("SOR 1");
    model.sol("sol1").feature("s2").feature("i1").feature("asamg1").feature("po").label("AMG Postsmoother 1");
    model.sol("sol1").feature("s2").feature("i1").feature("asamg1").feature("po").feature("soDef").label("SOR 1");
    model.sol("sol1").feature("s2").feature("i1").feature("asamg1").feature("cs").label("AMG Coarse Solver 1");
    model.sol("sol1").feature("s2").feature("i1").feature("asamg1").feature("cs").feature("dDef").label("Direct 1");
    model.sol("sol2").label("Solution Store 1");

    model.study("std1").runNoGen();

    model.sol("sol3").createAutoSequence("std2");
    model.sol("sol3").feature("su1").label("Solution Store 2.1");
    model.sol("sol4").label("Solution Store 2");

    model.study("std2").runNoGen();

    model.result().dataset("rev1").set("startangle", -90);
    model.result().dataset("rev1").set("revangle", 225);
    model.result().numerical("gev1").set("table", "tbl8");
    model.result().numerical("gev1").set("expr", new String[]{"psi_X", "r_X", "z_X"});
    model.result().numerical("gev1").set("unit", new String[]{"Wb", "m", "m"});
    model.result().numerical("gev1")
         .set("descr", new String[]{"\u03c8 \u0432 X-\u0442\u043e\u0447\u043a\u0435 (= \u03c8_b)", "\u041a\u043e\u043e\u0440\u0434\u0438\u043d\u0430\u0442\u044b X-\u0442\u043e\u0447\u043a\u0438", "\u041a\u043e\u043e\u0440\u0434\u0438\u043d\u0430\u0442\u044b X-\u0442\u043e\u0447\u043a\u0438"});
    model.result().numerical("gev1").setResult();
    model.result("pg5").label("Poloidal Magnetic Flux (mf)");
    model.result("pg5").set("frametype", "spatial");
    model.result("pg5").set("showlegendsmaxmin", true);
    model.result("pg5").set("smooth", "internal");
    model.result("pg5").feature("surf1").set("resolution", "normal");
    model.result("pg5").feature("con3").label("Magnetic Field Surfaces (plasma)");
    model.result("pg5").feature("con3").set("levelmethod", "levels");
    model.result("pg5").feature("con3").set("levels", "range(psi_X+0.01,0.5,30)");
    model.result("pg5").feature("con3").set("labelcolor", "custom");
    model.result("pg5").feature("con3").set("customlabelcolor", new double[]{1, 0, 0});
    model.result("pg5").feature("con3").set("coloring", "uniform");
    model.result("pg5").feature("con3").set("colorlegend", false);
    model.result("pg5").feature("con3").set("color", "black");
    model.result("pg5").feature("con3").set("resolution", "extrafine");
    model.result("pg5").feature("con3").set("smooth", "internal");
    model.result("pg5").feature("con3").set("resolution", "extrafine");
    model.result("pg5").feature("con2").label("Separatrix");
    model.result("pg5").feature("con2").set("levelmethod", "levels");
    model.result("pg5").feature("con2").set("levels", "psi_X");
    model.result("pg5").feature("con2").set("contourtype", "tubes");
    model.result("pg5").feature("con2").set("labelcolor", "black");
    model.result("pg5").feature("con2").set("radiusexpr", "0.025");
    model.result("pg5").feature("con2").set("tuberadiusscaleactive", true);
    model.result("pg5").feature("con2").set("coloring", "uniform");
    model.result("pg5").feature("con2").set("colorlegend", false);
    model.result("pg5").feature("con2").set("resolution", "extrafine");
    model.result("pg5").feature("con2").set("smooth", "internal");
    model.result("pg5").feature("con2").set("resolution", "extrafine");
    model.result("pg4").label("Current Density Norm (mf)");
    model.result("pg4").set("frametype", "spatial");
    model.result("pg4").set("showlegendsmaxmin", true);
    model.result("pg4").set("smooth", "internal");
    model.result("pg4").feature("surf1").set("colortable", "Prism");
    model.result("pg4").feature("surf1").set("colortabletrans", "nonlinear");
    model.result("pg4").feature("surf1").set("colorcalibration", -0.8);
    model.result("pg4").feature("surf1").set("resolution", "normal");
    model.result("pg4").feature("con3").label("Current Surfaces (plasma)");
    model.result("pg4").feature("con3").set("number", 25);
    model.result("pg4").feature("con3").set("labelcolor", "custom");
    model.result("pg4").feature("con3").set("customlabelcolor", new double[]{1, 0, 0});
    model.result("pg4").feature("con3").set("coloring", "uniform");
    model.result("pg4").feature("con3").set("colorlegend", false);
    model.result("pg4").feature("con3").set("color", "black");
    model.result("pg4").feature("con3").set("resolution", "extrafine");
    model.result("pg4").feature("con3").set("smooth", "internal");
    model.result("pg4").feature("con3").set("resolution", "extrafine");
    model.result("pg4").feature("con2").label("Separatrix");
    model.result("pg4").feature("con2").set("levelmethod", "levels");
    model.result("pg4").feature("con2").set("levels", "psi_X");
    model.result("pg4").feature("con2").set("contourtype", "tubes");
    model.result("pg4").feature("con2").set("labelcolor", "black");
    model.result("pg4").feature("con2").set("radiusexpr", "0.025");
    model.result("pg4").feature("con2").set("tuberadiusscaleactive", true);
    model.result("pg4").feature("con2").set("coloring", "uniform");
    model.result("pg4").feature("con2").set("colorlegend", false);
    model.result("pg4").feature("con2").set("resolution", "extrafine");
    model.result("pg4").feature("con2").set("smooth", "internal");
    model.result("pg4").feature("con2").set("resolution", "extrafine");
    model.result("pg6").label("Poloidal Magnetic Flux (mf) 1");
    model.result("pg6").set("looplevel", new int[]{1, 1});
    model.result("pg6").set("frametype", "spatial");
    model.result("pg6").set("showlegendsmaxmin", true);
    model.result("pg6").set("smooth", "internal");
    model.result("pg6").feature("surf1").set("resolution", "normal");
    model.result("pg6").feature("con3").label("Magnetic Field Surfaces (plasma)");
    model.result("pg6").feature("con3").set("levelmethod", "levels");
    model.result("pg6").feature("con3").set("levels", "range(psi_X+0.01,0.5,30)");
    model.result("pg6").feature("con3").set("labelcolor", "custom");
    model.result("pg6").feature("con3").set("customlabelcolor", new double[]{1, 0, 0});
    model.result("pg6").feature("con3").set("coloring", "uniform");
    model.result("pg6").feature("con3").set("colorlegend", false);
    model.result("pg6").feature("con3").set("color", "black");
    model.result("pg6").feature("con3").set("resolution", "extrafine");
    model.result("pg6").feature("con3").set("smooth", "internal");
    model.result("pg6").feature("con3").set("resolution", "extrafine");
    model.result("pg6").feature("con2").label("Separatrix");
    model.result("pg6").feature("con2").set("levelmethod", "levels");
    model.result("pg6").feature("con2").set("levels", "psi_X");
    model.result("pg6").feature("con2").set("contourtype", "tubes");
    model.result("pg6").feature("con2").set("labelcolor", "black");
    model.result("pg6").feature("con2").set("radiusexpr", "0.025");
    model.result("pg6").feature("con2").set("tuberadiusscaleactive", true);
    model.result("pg6").feature("con2").set("coloring", "uniform");
    model.result("pg6").feature("con2").set("colorlegend", false);
    model.result("pg6").feature("con2").set("resolution", "extrafine");
    model.result("pg6").feature("con2").set("smooth", "internal");
    model.result("pg6").feature("con2").set("resolution", "extrafine");

    model.nodeGroup("grp1").label("PF Coils");
    model.nodeGroup("grp1").add("coil1");
    model.nodeGroup("grp1").add("coil2");
    model.nodeGroup("grp1").add("coil3");
    model.nodeGroup("grp1").add("coil4");
    model.nodeGroup("grp1").add("coil5");
    model.nodeGroup("grp1").add("coil6");
    model.nodeGroup("grp2").label("CS Coils");
    model.nodeGroup("grp2").add("coil7");
    model.nodeGroup("grp2").add("coil8");
    model.nodeGroup("grp2").add("coil9");
    model.nodeGroup("grp2").add("coil10");
    model.nodeGroup("grp2").add("coil11");
    model.nodeGroup("grp2").add("coil12");

    return model;
  }

  public static void main(String[] args) {
    Model model = run();
    model = run2(model);
    run3(model);
  }

}
