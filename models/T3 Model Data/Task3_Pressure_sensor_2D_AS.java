/*
 * P.java
 */

import com.comsol.model.*;
import com.comsol.model.util.*;

/** Model exported on Dec 16 2026, 16:02 by COMSOL 6.4.0.293. */
public class P {

  public static Model run() {
    Model model = ModelUtil.create("Model");

    model
         .modelPath("C:\\0. Users\\YandexDisk\\\u041a\u043e\u043c\u043f\u044c\u044e\u0442\u0435\u0440 DESKTOP-6OBKD3F\\Work\\\u0424\u0438\u0437\u0442\u0435\u0445\\3. \u041a\u0430\u0444\u0435\u0434\u0440\u0430\\\u041a\u0443\u0440\u0441 \u041f\u0440\u0438\u043c\u0435\u043d\u0435\u043d\u0438\u0435 \u0440\u0430\u0441\u0447\u0435\u0442\u043d\u044b\u0445 \u043f\u0430\u043a\u0435\u0442\u043e\u0432 \u0434\u043b\u044f \u0440\u0435\u0448\u0435\u043d\u0438\u044f \u043a\u043e\u043c\u043f\u043b\u0435\u043a\u0441\u043d\u044b\u0445 \u0444\u0438\u0437\u0438\u0447\u0435\u0441\u043a\u0438\u0445 \u0437\u0430\u0434\u0430\u0447\\\u041c\u0430\u0442\u0435\u0440\u0438\u0430\u043b\u044b \u043a\u0443\u0440\u0441\u0430\\\u041c\u043e\u0434\u0435\u043b\u0438 \u0434\u043b\u044f \u043a\u0443\u0440\u0441\u0430\\\u0417\u0430\u0434\u0430\u0447\u0430 3");

    model.label("2.5D Pressure sensor.mph");

    model.param()
         .set("system_diameter", "4[mm]", "\u0414\u0438\u0430\u043c\u0435\u0442\u0440 \u0434\u0430\u0442\u0447\u0438\u043a\u0430");
    model.param()
         .set("waveguide_1", "40[mm]", "\u0414\u043b\u0438\u043d\u0430 \u0432\u043e\u043b\u043d\u043e\u0432\u043e\u0434\u0430 1");
    model.param()
         .set("waveguide_2", "80[mm]", "\u0414\u043b\u0438\u043d\u0430 \u0432\u043e\u043b\u043d\u043e\u0432\u043e\u0434\u0430 2");
    model.param()
         .set("piezo_height", "0.5[mm]", "\u0422\u043e\u043b\u0449\u0438\u043d\u0430 \u043f\u044c\u0435\u0437\u043e\u044d\u043b\u0435\u043c\u0435\u043d\u0442\u0430");
    model.param().group().create("par2");
    model.param("par2")
         .set("pulse_pressure_amplitude", "1[atm]", "\u0410\u043c\u043f\u043b\u0438\u0442\u0443\u0434\u0430 \u0438\u043c\u043f\u0443\u043b\u044c\u0441\u0430 \u0434\u0430\u0432\u043b\u0435\u043d\u0438\u044f");
    model.param("par2")
         .set("pulse_duration", "10[us]", "\u0414\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c \u0438\u043c\u043f\u0443\u043b\u044c\u0441\u0430 \u0434\u0430\u0432\u043b\u0435\u043d\u0438\u044f");
    model.param("par2")
         .set("pulse_rise_fall_time", "0.1[us]", "\u0414\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c \u0444\u0440\u043e\u043d\u0442\u0430 \u0434\u0430\u0432\u043b\u0435\u043d\u0438\u044f");
    model.param().group().create("par3");
    model.param("par3")
         .set("end_time", "100[us]", "\u0412\u0440\u0435\u043c\u044f \u0440\u0430\u0441\u0447\u0435\u0442\u0430");
    model.param("par3").set("mesh_size", "0.3[mm]");
    model.param().group().create("par4");
    model.param("par4")
         .set("R_wire", "1[\u03a9]", "\u0421\u043e\u043f\u0440\u043e\u0442\u0438\u0432\u043b\u0435\u043d\u0438\u0435 \u043f\u0440\u043e\u0432\u043e\u0434\u043e\u0432");
    model.param("par4")
         .set("C_int", "1000[pF]", "\u0415\u043c\u043a\u043e\u0441\u0442\u044c \u0438\u043d\u0442\u0435\u0433\u0440\u0430\u0442\u043e\u0440\u0430");
    model.param("par4")
         .set("R_scope", "1[M\u03a9]", "\u0421\u043e\u043f\u0440\u043e\u0442\u0438\u0432\u043b\u0435\u043d\u0438\u0435 \u043e\u0441\u0446\u0438\u043b\u043b\u043e\u0433\u0440\u0430\u0444\u0430");
    model.param().label("Geometry Parameters");
    model.param("par2").label("Pulse Parameters");
    model.param("par3").label("Calculation Parameters");
    model.param("par4").label("Circuit Parameters");

    model.component().create("comp1", true);

    model.component("comp1").geom().create("geom1", 2);

    model.result().table().create("evl2", "Table");

    model.func().create("rect1", "Rectangle");
    model.func("rect1").set("funcname", "pulse_pressure");
    model.func("rect1").set("lower", "pulse_rise_fall_time/2");
    model.func("rect1").set("upper", "pulse_duration-pulse_rise_fall_time/2");
    model.func("rect1").set("amplitude", "pulse_pressure_amplitude");
    model.func("rect1").set("smooth", "pulse_rise_fall_time");
    model.func("rect1").set("plotlimitsactive", true);
    model.func("rect1").set("plotlowerlimit", "-1E-6");
    model.func("rect1").set("plotupperlimit", "1E-6");

    model.component("comp1").geom("geom1").axisymmetric(true);

    model.component("comp1").mesh().create("mesh1");

    model.component("comp1").geom("geom1").lengthUnit("mm");
    model.component("comp1").geom("geom1").create("r1", "Rectangle");
    model.component("comp1").geom("geom1").feature("r1")
         .set("size", new String[]{"system_diameter/2", "waveguide_2"});
    model.component("comp1").geom("geom1").create("r2", "Rectangle");
    model.component("comp1").geom("geom1").feature("r2")
         .set("size", new String[]{"system_diameter/2", "piezo_height"});
    model.component("comp1").geom("geom1").feature("r2").set("pos", new String[]{"0", "waveguide_2"});
    model.component("comp1").geom("geom1").create("r3", "Rectangle");
    model.component("comp1").geom("geom1").feature("r3")
         .set("size", new String[]{"system_diameter/2", "waveguide_1"});
    model.component("comp1").geom("geom1").feature("r3").set("pos", new String[]{"0", "waveguide_2+piezo_height"});
    model.component("comp1").geom("geom1").run();

    model.view().create("view2", 3);
    model.view().create("view3", 3);
    model.view().create("view4", 3);
    model.view().create("view5", 3);
    model.view().create("view6", 3);
    model.view().create("view7", 3);
    model.view().create("view8", 3);
    model.view().create("view9", 3);

    model.component("comp1").material().create("mat1", "Common");
    model.component("comp1").material().create("mat2", "Common");
    model.component("comp1").material().create("mat3", "Common");
    model.component("comp1").material("mat1").selection().set();
    model.component("comp1").material("mat1").propertyGroup()
         .create("Enu", "Enu", "Young's modulus and Poisson's ratio");
    model.component("comp1").material("mat1").propertyGroup().create("linzRes", "linzRes", "Linearized resistivity");
    model.component("comp1").material("mat1").selection().set(1);
    model.component("comp1").material("mat2").selection().set(2);
    model.component("comp1").material("mat2").propertyGroup()
         .create("StrainCharge", "StrainCharge", "Strain-charge form");
    model.component("comp1").material("mat2").propertyGroup()
         .create("StressCharge", "StressCharge", "Stress-charge form");
    model.component("comp1").material("mat3").selection().set(3);
    model.component("comp1").material("mat3").propertyGroup()
         .create("Enu", "Enu", "Young's modulus and Poisson's ratio");
    model.component("comp1").material("mat3").propertyGroup()
         .create("RefractiveIndex", "RefractiveIndex", "Refractive index");

    model.component("comp1").physics().create("es", "Electrostatics", "geom1");
    model.component("comp1").physics("es").selection().set();
    model.component("comp1").physics("es").create("ccnp1", "ChargeConservationPiezo", 2);
    model.component("comp1").physics("es").feature("ccnp1").selection().set(2);
    model.component("comp1").physics("es").create("term1", "Terminal", 1);
    model.component("comp1").physics("es").feature("term1").selection().set(6);
    model.component("comp1").physics("es").create("gnd1", "Ground", 1);
    model.component("comp1").physics("es").feature("gnd1").selection().set(4);
    model.component("comp1").physics().create("solid", "SolidMechanics", "geom1");
    model.component("comp1").physics("solid").create("pzm1", "PiezoelectricMaterialModel", 2);
    model.component("comp1").physics("solid").feature("pzm1").selection().set(2);
    model.component("comp1").physics("solid").create("bndl1", "BoundaryLoad", 1);
    model.component("comp1").physics("solid").feature("bndl1").selection().set(7);
    model.component("comp1").physics("solid").create("roll1", "Roller", 1);
    model.component("comp1").physics("solid").feature("roll1").selection().set(8, 9, 10);
    model.component("comp1").physics("solid").create("fix1", "Fixed", 1);
    model.component("comp1").physics("solid").feature("fix1").selection().set(2);
    model.component("comp1").physics().create("cir", "Circuit", "geom1");
    model.component("comp1").physics("cir").create("IvsU1", "ModelDeviceIV", -1);
    model.component("comp1").physics("cir").create("R1", "Resistor", -1);
    model.component("comp1").physics("cir").create("C1", "Capacitor", -1);
    model.component("comp1").physics("cir").create("R2", "Resistor", -1);

    model.component("comp1").multiphysics().create("pze1", "PiezoelectricEffect", 2);

    model.component("comp1").mesh("mesh1").create("map1", "Map");
    model.component("comp1").mesh("mesh1").feature("map1").selection().geom("geom1", 2);
    model.component("comp1").mesh("mesh1").feature("map1").selection().set(1, 2, 3);
    model.component("comp1").mesh("mesh1").feature("map1").create("dis1", "Distribution");
    model.component("comp1").mesh("mesh1").feature("map1").create("dis2", "Distribution");
    model.component("comp1").mesh("mesh1").feature("map1").create("dis3", "Distribution");
    model.component("comp1").mesh("mesh1").feature("map1").create("dis4", "Distribution");
    model.component("comp1").mesh("mesh1").feature("map1").feature("dis1").selection().set(7);
    model.component("comp1").mesh("mesh1").feature("map1").feature("dis2").selection().set(8);
    model.component("comp1").mesh("mesh1").feature("map1").feature("dis3").selection().set(9);
    model.component("comp1").mesh("mesh1").feature("map1").feature("dis4").selection().set(10);

    model.result().table("evl2").label("Evaluation 2D");
    model.result().table("evl2").comments("Interactive 2D values");

    model.component("comp1").view("view1").axis().set("xmin", -33.11035919189453);
    model.component("comp1").view("view1").axis().set("xmax", 79.07168579101562);
    model.component("comp1").view("view1").axis().set("ymin", 66.4073257446289);
    model.component("comp1").view("view1").axis().set("ymax", 128.1458282470703);

    model.component("comp1").material("mat1").label("Copper");
    model.component("comp1").material("mat1").set("family", "copper");
    model.component("comp1").material("mat1").propertyGroup("def")
         .set("relpermeability", new String[]{"1", "0", "0", "0", "1", "0", "0", "0", "1"});
    model.component("comp1").material("mat1").propertyGroup("def")
         .set("electricconductivity", new String[]{"5.998e7[S/m]", "0", "0", "0", "5.998e7[S/m]", "0", "0", "0", "5.998e7[S/m]"});
    model.component("comp1").material("mat1").propertyGroup("def")
         .set("thermalexpansioncoefficient", new String[]{"17e-6[1/K]", "0", "0", "0", "17e-6[1/K]", "0", "0", "0", "17e-6[1/K]"});
    model.component("comp1").material("mat1").propertyGroup("def").set("heatcapacity", "385[J/(kg*K)]");
    model.component("comp1").material("mat1").propertyGroup("def")
         .set("relpermittivity", new String[]{"1", "0", "0", "0", "1", "0", "0", "0", "1"});
    model.component("comp1").material("mat1").propertyGroup("def").set("density", "8960[kg/m^3]");
    model.component("comp1").material("mat1").propertyGroup("def")
         .set("thermalconductivity", new String[]{"400[W/(m*K)]", "0", "0", "0", "400[W/(m*K)]", "0", "0", "0", "400[W/(m*K)]"});
    model.component("comp1").material("mat1").propertyGroup("Enu").set("E", "110[GPa]");
    model.component("comp1").material("mat1").propertyGroup("Enu").set("nu", "0.35");
    model.component("comp1").material("mat1").propertyGroup("linzRes").set("rho0", "1.72e-8[ohm*m]");
    model.component("comp1").material("mat1").propertyGroup("linzRes").set("alpha", "0.0039[1/K]");
    model.component("comp1").material("mat1").propertyGroup("linzRes").set("Tref", "298[K]");
    model.component("comp1").material("mat1").propertyGroup("linzRes").addInput("temperature");
    model.component("comp1").material("mat2").label("Lead Zirconate Titanate (PZT-8)");
    model.component("comp1").material("mat2").set("family", "custom");
    model.component("comp1").material("mat2").set("customspecular", new double[]{0.7843137254901961, 1, 1});
    model.component("comp1").material("mat2").set("diffuse", "custom");
    model.component("comp1").material("mat2")
         .set("customdiffuse", new double[]{0.7843137254901961, 0.7843137254901961, 0.7843137254901961});
    model.component("comp1").material("mat2").set("ambient", "custom");
    model.component("comp1").material("mat2")
         .set("customambient", new double[]{0.7843137254901961, 0.7843137254901961, 0.7843137254901961});
    model.component("comp1").material("mat2").set("noise", true);
    model.component("comp1").material("mat2").set("fresnel", 0.9);
    model.component("comp1").material("mat2").set("roughness", 0.1);
    model.component("comp1").material("mat2").set("diffusewrap", 0);
    model.component("comp1").material("mat2").set("reflectance", 0);
    model.component("comp1").material("mat2").propertyGroup("def")
         .set("relpermittivity", new String[]{"904.4", "0", "0", "0", "904.4", "0", "0", "0", "561.6"});
    model.component("comp1").material("mat2").propertyGroup("def").set("density", "7600[kg/m^3]");
    model.component("comp1").material("mat2").propertyGroup("StrainCharge").label("Strain-charge form");
    model.component("comp1").material("mat2").propertyGroup("StrainCharge")
         .set("sE", new String[]{"1.15e-011[1/Pa]", "-3.7e-012[1/Pa]", "-4.8e-012[1/Pa]", "0[1/Pa]", "0[1/Pa]", "0[1/Pa]", "-3.7e-012[1/Pa]", "1.15e-011[1/Pa]", "-4.8e-012[1/Pa]", "0[1/Pa]", 
         "0[1/Pa]", "0[1/Pa]", "-4.8e-012[1/Pa]", "-4.8e-012[1/Pa]", "1.35e-011[1/Pa]", "0[1/Pa]", "0[1/Pa]", "0[1/Pa]", "0[1/Pa]", "0[1/Pa]", 
         "0[1/Pa]", "3.19e-011[1/Pa]", "0[1/Pa]", "0[1/Pa]", "0[1/Pa]", "0[1/Pa]", "0[1/Pa]", "0[1/Pa]", "3.19e-011[1/Pa]", "0[1/Pa]", 
         "0[1/Pa]", "0[1/Pa]", "0[1/Pa]", "0[1/Pa]", "0[1/Pa]", "3.04e-011[1/Pa]"});
    model.component("comp1").material("mat2").propertyGroup("StrainCharge")
         .set("dET", new String[]{"0[C/N]", "0[C/N]", "-9.7e-011[C/N]", "0[C/N]", "0[C/N]", "-9.7e-011[C/N]", "0[C/N]", "0[C/N]", "2.25e-010[C/N]", "0[C/N]", 
         "3.3e-010[C/N]", "0[C/N]", "3.3e-010[C/N]", "0[C/N]", "0[C/N]", "0[C/N]", "0[C/N]", "0[C/N]"});
    model.component("comp1").material("mat2").propertyGroup("StrainCharge")
         .set("epsilonrT", new String[]{"1290", "0", "0", "0", "1290", "0", "0", "0", "1000"});
    model.component("comp1").material("mat2").propertyGroup("StressCharge").label("Stress-charge form");
    model.component("comp1").material("mat2").propertyGroup("StressCharge")
         .set("cE", new String[]{"1.46876e+011[Pa]", "8.1087e+010[Pa]", "8.10537e+010[Pa]", "0[Pa]", "0[Pa]", "0[Pa]", "8.1087e+010[Pa]", "1.46876e+011[Pa]", "8.10537e+010[Pa]", "0[Pa]", 
         "0[Pa]", "0[Pa]", "8.10537e+010[Pa]", "8.10537e+010[Pa]", "1.31712e+011[Pa]", "0[Pa]", "0[Pa]", "0[Pa]", "0[Pa]", "0[Pa]", 
         "0[Pa]", "3.1348e+010[Pa]", "0[Pa]", "0[Pa]", "0[Pa]", "0[Pa]", "0[Pa]", "0[Pa]", "3.1348e+010[Pa]", "0[Pa]", 
         "0[Pa]", "0[Pa]", "0[Pa]", "0[Pa]", "0[Pa]", "3.28947e+010[Pa]"});
    model.component("comp1").material("mat2").propertyGroup("StressCharge")
         .set("eES", new String[]{"0[C/m^2]", "0[C/m^2]", "-3.87538[C/m^2]", "0[C/m^2]", "0[C/m^2]", "-3.87538[C/m^2]", "0[C/m^2]", "0[C/m^2]", "13.9108[C/m^2]", "0[C/m^2]", 
         "10.3448[C/m^2]", "0[C/m^2]", "10.3448[C/m^2]", "0[C/m^2]", "0[C/m^2]", "0[C/m^2]", "0[C/m^2]", "0[C/m^2]"});
    model.component("comp1").material("mat2").propertyGroup("StressCharge")
         .set("epsilonrS", new String[]{"904.4", "0", "0", "0", "904.4", "0", "0", "0", "561.6"});
    model.component("comp1").material("mat3").label("Silica glass");
    model.component("comp1").material("mat3").set("family", "custom");
    model.component("comp1").material("mat3").set("diffuse", "custom");
    model.component("comp1").material("mat3").set("ambient", "custom");
    model.component("comp1").material("mat3").set("noise", true);
    model.component("comp1").material("mat3").set("fresnel", 0.99);
    model.component("comp1").material("mat3").set("roughness", 0.02);
    model.component("comp1").material("mat3").set("diffusewrap", 0);
    model.component("comp1").material("mat3").set("reflectance", 0);
    model.component("comp1").material("mat3").propertyGroup("def")
         .set("relpermeability", new String[]{"1", "0", "0", "0", "1", "0", "0", "0", "1"});
    model.component("comp1").material("mat3").propertyGroup("def")
         .set("electricconductivity", new String[]{"1e-14[S/m]", "0", "0", "0", "1e-14[S/m]", "0", "0", "0", "1e-14[S/m]"});
    model.component("comp1").material("mat3").propertyGroup("def")
         .set("thermalexpansioncoefficient", new String[]{"0.55e-6[1/K]", "0", "0", "0", "0.55e-6[1/K]", "0", "0", "0", "0.55e-6[1/K]"});
    model.component("comp1").material("mat3").propertyGroup("def").set("heatcapacity", "703[J/(kg*K)]");
    model.component("comp1").material("mat3").propertyGroup("def")
         .set("relpermittivity", new String[]{"3.75", "0", "0", "0", "3.75", "0", "0", "0", "3.75"});
    model.component("comp1").material("mat3").propertyGroup("def").set("density", "2203[kg/m^3]");
    model.component("comp1").material("mat3").propertyGroup("def")
         .set("thermalconductivity", new String[]{"1.38[W/(m*K)]", "0", "0", "0", "1.38[W/(m*K)]", "0", "0", "0", "1.38[W/(m*K)]"});
    model.component("comp1").material("mat3").propertyGroup("Enu").set("E", "73.1[GPa]");
    model.component("comp1").material("mat3").propertyGroup("Enu").set("nu", "0.17");
    model.component("comp1").material("mat3").propertyGroup("RefractiveIndex")
         .set("n", new String[]{"1.45", "0", "0", "0", "1.45", "0", "0", "0", "1.45"});

    model.component("comp1").physics("es").selection().set(2);
    model.component("comp1").physics("es").feature("term1").set("TerminalType", "Circuit");
    model.component("comp1").physics("es").feature("term1")
         .set("circuitConnectionStatus", "circuitConnectedProperly");
    model.component("comp1").physics("es").feature("term1")
         .set("derivedInformationMessage", "Connected to Electrical Circuit, External I vs. U 1");
    model.component("comp1").physics("es").feature("term1").set("toBeReferencedElectricalCircuitTag", "cir");
    model.component("comp1").physics("solid").feature("bndl1").set("forceType", "FollowerPressure");
    model.component("comp1").physics("solid").feature("bndl1").set("pressure", "pulse_pressure(t)");
    model.component("comp1").physics("cir").feature("IvsU1").set("V_src", "root.comp1.es.V0_1");
    model.component("comp1").physics("cir").feature("IvsU1").set("Connections", new int[][]{{1}, {0}});
    model.component("comp1").physics("cir").feature("R1").set("R", "R_wire");
    model.component("comp1").physics("cir").feature("R1").set("Connections", new int[][]{{1}, {2}});
    model.component("comp1").physics("cir").feature("C1").set("C", "C_int");
    model.component("comp1").physics("cir").feature("C1").set("Connections", new int[][]{{2}, {0}});
    model.component("comp1").physics("cir").feature("R2").set("R", "R_scope");
    model.component("comp1").physics("cir").feature("R2").set("Connections", new int[][]{{2}, {0}});

    model.component("comp1").multiphysics("pze1").set("InitializePiezoCoupling", 1);

    model.component("comp1").mesh("mesh1").feature("map1").feature("dis1").set("numelem", 1);
    model.component("comp1").mesh("mesh1").feature("map1").feature("dis2")
         .set("numelem", "max(floor(waveguide_2/mesh_size), 1)");
    model.component("comp1").mesh("mesh1").feature("map1").feature("dis3")
         .set("numelem", "max(floor(piezo_height/mesh_size), 1)");
    model.component("comp1").mesh("mesh1").feature("map1").feature("dis4")
         .set("numelem", "max(floor(waveguide_1/mesh_size), 1)");
    model.component("comp1").mesh("mesh1").run();

    model.study().create("std1");
    model.study("std1").create("param", "Parametric");
    model.study("std1").create("time", "Transient");
    model.study("std1").feature("time")
         .set("activate", new String[]{"es", "on", "solid", "on", "cir", "off", "frame:spatial1", "on", "frame:material1", "on", 
         "comp1", "on"});
    model.study().create("std2");
    model.study("std2").create("param", "Parametric");
    model.study("std2").create("time", "Transient");
    model.study().create("std3");
    model.study("std3").create("param", "Parametric");
    model.study("std3").create("time", "Transient");

    model.sol().create("sol1");
    model.sol("sol1").attach("std1");
    model.sol("sol1").create("st1", "StudyStep");
    model.sol("sol1").create("v1", "Variables");
    model.sol("sol1").create("t1", "Time");
    model.sol("sol1").feature("t1").create("fc1", "FullyCoupled");
    model.sol("sol1").feature("t1").feature().remove("fcDef");
    model.sol().create("sol17");
    model.sol("sol17").study("std1");
    model.sol("sol17").label("Parametric Solutions 1");
    model.sol().create("sol2");

    model.result().dataset().remove("dset3");
    model.result().dataset("dset2").set("solution", "sol2");

    model.sol("sol2").attach("std2");
    model.sol("sol2").create("st1", "StudyStep");
    model.sol("sol2").create("v1", "Variables");
    model.sol("sol2").create("t1", "Time");
    model.sol("sol2").feature("t1").create("fc1", "FullyCoupled");
    model.sol("sol2").feature("t1").feature().remove("fcDef");
    model.sol().create("sol23");
    model.sol("sol23").study("std2");
    model.sol("sol23").label("Parametric Solutions 3");
    model.sol().create("sol3");

    model.result().dataset().remove("dset4");
    model.result().dataset("dset3").set("solution", "sol3");

    model.sol("sol3").attach("std3");
    model.sol("sol3").create("st1", "StudyStep");
    model.sol("sol3").create("v1", "Variables");
    model.sol("sol3").create("t1", "Time");
    model.sol("sol3").feature("t1").create("fc1", "FullyCoupled");
    model.sol("sol3").feature("t1").feature().remove("fcDef");
    model.sol().create("sol4");
    model.sol("sol4").study("std3");
    model.sol("sol4").label("Parametric Solutions 2");

    model.result().dataset().create("rev1", "Revolve2D");
    model.result().dataset().create("dset1solidrev", "Revolve2D");
    model.result().dataset().create("rev2", "Revolve2D");
    model.result().dataset().create("dset2solidrev", "Revolve2D");
    model.result().dataset().create("dset4solidrev", "Revolve2D");
    model.result().dataset().create("dset3solidrev", "Revolve2D");
    model.result().dataset().create("dset5", "Solution");
    model.result().dataset().create("dset6", "Solution");
    model.result().dataset().create("rev3", "Revolve2D");
    model.result().dataset().create("dset6solidrev", "Revolve2D");
    model.result().dataset("rev2").set("data", "dset2");
    model.result().dataset("dset2solidrev").set("data", "dset2");
    model.result().dataset("dset4solidrev").set("data", "dset4");
    model.result().dataset("dset3solidrev").set("data", "dset3");
    model.result().dataset("dset5").set("solution", "sol17");
    model.result().dataset("dset6").set("solution", "sol23");
    model.result().dataset("rev3").set("data", "dset6");
    model.result().dataset("dset6solidrev").set("data", "dset6");
    model.result().create("pg1", "PlotGroup2D");
    model.result().create("pg3", "PlotGroup2D");
    model.result().create("pg4", "PlotGroup2D");
    model.result().create("pg16", "PlotGroup1D");
    model.result().create("pg5", "PlotGroup1D");
    model.result().create("pg6", "PlotGroup2D");
    model.result().create("pg8", "PlotGroup2D");
    model.result().create("pg9", "PlotGroup2D");
    model.result().create("pg10", "PlotGroup1D");
    model.result().create("pg11", "PlotGroup2D");
    model.result().create("pg13", "PlotGroup2D");
    model.result().create("pg14", "PlotGroup2D");
    model.result().create("pg15", "PlotGroup1D");
    model.result("pg1").create("surf1", "Surface");
    model.result("pg1").create("str1", "Streamline");
    model.result("pg1").feature("str1").selection().set(3, 4, 6, 9);
    model.result("pg1").feature("str1").create("filt1", "Filter");
    model.result("pg1").feature("str1").feature("filt1").set("expr", "!isScalingSystemDomain");
    model.result("pg3").create("surf1", "Surface");
    model.result("pg3").create("str1", "Streamline");
    model.result("pg3").feature("surf1").set("expr", "es.normE");
    model.result("pg3").feature("str1").selection().set(3, 4, 6, 9);
    model.result("pg3").feature("str1").create("filt1", "Filter");
    model.result("pg3").feature("str1").feature("filt1").set("expr", "!isScalingSystemDomain");
    model.result("pg4").set("data", "dset5");
    model.result("pg4").create("surf1", "Surface");
    model.result("pg4").create("surf2", "Surface");
    model.result("pg4").feature("surf1").set("expr", "solid.misesGp");
    model.result("pg4").feature("surf1").create("def", "Deform");
    model.result("pg4").feature("surf2").set("expr", "solid.misesGp");
    model.result("pg4").feature("surf2").create("def", "Deform");
    model.result("pg16").set("data", "dset5");
    model.result("pg16").create("lngr1", "LineGraph");
    model.result("pg16").feature("lngr1").set("xdata", "expr");
    model.result("pg16").feature("lngr1").selection().set(5);
    model.result("pg16").feature("lngr1").set("expr", "solid.misesGp");
    model.result("pg5").set("data", "dset5");
    model.result("pg5").create("glob1", "Global");
    model.result("pg5").feature("glob1").set("expr", new String[]{"es.V0_1"});
    model.result("pg6").set("data", "dset6");
    model.result("pg6").create("surf1", "Surface");
    model.result("pg6").create("str1", "Streamline");
    model.result("pg6").feature("str1").selection().set(3, 4, 6, 9);
    model.result("pg6").feature("str1").create("filt1", "Filter");
    model.result("pg6").feature("str1").feature("filt1").set("expr", "!isScalingSystemDomain");
    model.result("pg8").set("data", "dset6");
    model.result("pg8").create("surf1", "Surface");
    model.result("pg8").create("str1", "Streamline");
    model.result("pg8").feature("surf1").set("expr", "es.normE");
    model.result("pg8").feature("str1").selection().set(3, 4, 6, 9);
    model.result("pg8").feature("str1").create("filt1", "Filter");
    model.result("pg8").feature("str1").feature("filt1").set("expr", "!isScalingSystemDomain");
    model.result("pg9").set("data", "dset6");
    model.result("pg9").create("surf1", "Surface");
    model.result("pg9").feature("surf1").set("expr", "solid.misesGp");
    model.result("pg9").feature("surf1").create("def", "Deform");
    model.result("pg10").set("data", "dset6");
    model.result("pg10").create("glob1", "Global");
    model.result("pg10").feature("glob1").set("expr", new String[]{"cir.v_2"});
    model.result("pg11").set("data", "dset4");
    model.result("pg11").create("surf1", "Surface");
    model.result("pg11").create("str1", "Streamline");
    model.result("pg11").feature("str1").selection().set(3, 4, 6, 9);
    model.result("pg11").feature("str1").create("filt1", "Filter");
    model.result("pg11").feature("str1").feature("filt1").set("expr", "!isScalingSystemDomain");
    model.result("pg13").set("data", "dset4");
    model.result("pg13").create("surf1", "Surface");
    model.result("pg13").create("str1", "Streamline");
    model.result("pg13").feature("surf1").set("expr", "es.normE");
    model.result("pg13").feature("str1").selection().set(3, 4, 6, 9);
    model.result("pg13").feature("str1").create("filt1", "Filter");
    model.result("pg13").feature("str1").feature("filt1").set("expr", "!isScalingSystemDomain");
    model.result("pg14").set("data", "dset4");
    model.result("pg14").create("surf1", "Surface");
    model.result("pg14").feature("surf1").set("expr", "solid.misesGp");
    model.result("pg14").feature("surf1").create("def", "Deform");
    model.result("pg15").set("data", "dset4");
    model.result("pg15").create("glob1", "Global");
    model.result("pg15").feature("glob1").set("expr", new String[]{"cir.v_2"});
    model.result().export().create("plot1", "Plot");
    model.result().export().create("plot2", "Plot");

    model.study("std1").feature("param").set("pname", new String[]{"mesh_size"});
    model.study("std1").feature("param").set("plistarr", new String[]{"{1, 0.3, 0.1, 0.03, 0.01}"});
    model.study("std1").feature("param").set("punit", new String[]{"mm"});
    model.study("std1").feature("time").set("tunit", "\u00b5s");
    model.study("std1").feature("time").set("tlist", "range(0,0.1,end_time)");
    model.study("std2").feature("param").set("pname", new String[]{"pulse_duration"});
    model.study("std2").feature("param").set("plistarr", new String[]{"{10, 25, 50}"});
    model.study("std2").feature("param").set("punit", new String[]{"us"});
    model.study("std2").feature("time").set("tunit", "\u00b5s");
    model.study("std2").feature("time").set("tlist", "range(0,0.1,end_time)");
    model.study("std3").feature("param").set("sweeptype", "filled");
    model.study("std3").feature("param").set("pname", new String[]{"C_int", "R_scope", "R_wire"});
    model.study("std3").feature("param")
         .set("plistarr", new String[]{"{10000, 1000, 100}", "{0.1, 1}", "{1, 1000}"});
    model.study("std3").feature("param").set("punit", new String[]{"pF", "M\u03a9", "\u03a9"});
    model.study("std3").feature("time").set("tunit", "\u00b5s");
    model.study("std3").feature("time").set("tlist", "range(0,0.1,end_time/2)");
    model.study("std1").createAutoSequences("jobs");

    model.batch("p2").feature("so1").set("psol", "sol17");

    model.study("std2").createAutoSequences("jobs");

    model.batch("p3").feature("so1").set("psol", "sol23");

    model.study("std3").createAutoSequences("jobs");

    model.batch("p1").feature("so1").set("psol", "sol4");

    model.sol("sol1").feature("st1").label("Compile Equations: Time Dependent");
    model.sol("sol1").feature("v1").label("Dependent Variables 1.1");
    model.sol("sol1").feature("v1")
         .set("clist", new String[]{"{range(0[\u00b5s], 0.1[\u00b5s], end_time)}", "0.01[\u00b5s]"});
    model.sol("sol1").feature("v1").feature("comp1_u").set("scalemethod", "manual");
    model.sol("sol1").feature("v1").feature("comp1_u").set("scaleval", "1e-2*0.12051659636747131");
    model.sol("sol1").feature("t1").label("Time-Dependent Solver 1.1");
    model.sol("sol1").feature("t1").set("tunit", "\u00b5s");
    model.sol("sol1").feature("t1").set("tlist", "range(0,0.1,end_time)");
    model.sol("sol1").feature("t1").set("rtol", 0.001);
    model.sol("sol1").feature("t1").set("timemethod", "genalpha");
    model.sol("sol1").feature("t1").set("tstepsgenalpha", "manual");
    model.sol("sol1").feature("t1").set("timestepgenalpha", "10 [ns]");
    model.sol("sol1").feature("t1").feature("dDef").label("Direct 1");
    model.sol("sol1").feature("t1").feature("aDef").label("Advanced 1");
    model.sol("sol1").feature("t1").feature("aDef").set("cachepattern", true);
    model.sol("sol1").feature("t1").feature("fc1").label("Fully Coupled 1.1");

    model.study("std1").runNoGen();

    model.sol("sol2").label("Solution 3.1");
    model.sol("sol2").feature("st1").label("Compile Equations: Time Dependent");
    model.sol("sol2").feature("v1").label("Dependent Variables 1.1");
    model.sol("sol2").feature("v1")
         .set("clist", new String[]{"{range(0[\u00b5s], 0.1[\u00b5s], end_time)}", "0.01[\u00b5s]"});
    model.sol("sol2").feature("v1").feature("comp1_u").set("scalemethod", "manual");
    model.sol("sol2").feature("v1").feature("comp1_u").set("scaleval", "1e-2*0.12051659636747131");
    model.sol("sol2").feature("t1").label("Time-Dependent Solver 1.1");
    model.sol("sol2").feature("t1").set("tunit", "\u00b5s");
    model.sol("sol2").feature("t1").set("tlist", "range(0,0.1,end_time)");
    model.sol("sol2").feature("t1").set("rtol", 0.001);
    model.sol("sol2").feature("t1").set("timemethod", "genalpha");
    model.sol("sol2").feature("t1").set("tstepsgenalpha", "manual");
    model.sol("sol2").feature("t1").set("timestepgenalpha", "10[ns]");
    model.sol("sol2").feature("t1").feature("dDef").label("Direct 1");

    return model;
  }

  public static Model run2(Model model) {
    model.sol("sol2").feature("t1").feature("aDef").label("Advanced 1");
    model.sol("sol2").feature("t1").feature("aDef").set("cachepattern", true);
    model.sol("sol2").feature("t1").feature("fc1").label("Fully Coupled 1.1");

    model.study("std2").runNoGen();

    model.sol("sol3").label("Solution 4");
    model.sol("sol3").feature("st1").label("Compile Equations: Time Dependent");
    model.sol("sol3").feature("v1").label("Dependent Variables 1.1");
    model.sol("sol3").feature("v1")
         .set("clist", new String[]{"{range(0[\u00b5s], 0.1[\u00b5s], end_time/2)}", "0.01[\u00b5s]"});
    model.sol("sol3").feature("v1").feature("comp1_u").set("scalemethod", "manual");
    model.sol("sol3").feature("v1").feature("comp1_u").set("scaleval", "1e-2*0.12051659636747131");
    model.sol("sol3").feature("t1").label("Time-Dependent Solver 1.1");
    model.sol("sol3").feature("t1").set("tunit", "\u00b5s");
    model.sol("sol3").feature("t1").set("tlist", "range(0,0.1,end_time/2)");
    model.sol("sol3").feature("t1").set("rtol", 0.001);
    model.sol("sol3").feature("t1").set("timemethod", "genalpha");
    model.sol("sol3").feature("t1").set("tstepsgenalpha", "manual");
    model.sol("sol3").feature("t1").set("timestepgenalpha", "10[ns]");
    model.sol("sol3").feature("t1").feature("dDef").label("Direct 1");
    model.sol("sol3").feature("t1").feature("aDef").label("Advanced 1");
    model.sol("sol3").feature("t1").feature("aDef").set("cachepattern", true);
    model.sol("sol3").feature("t1").feature("fc1").label("Fully Coupled 1.1");

    model.study("std3").runNoGen();

    model.result().dataset("rev1").set("startangle", -90);
    model.result().dataset("rev1").set("revangle", 225);
    model.result().dataset("dset1solidrev").set("startangle", -90);
    model.result().dataset("dset1solidrev").set("revangle", 225);
    model.result().dataset("rev2").set("startangle", -90);
    model.result().dataset("rev2").set("revangle", 225);
    model.result().dataset("dset2solidrev").set("startangle", -90);
    model.result().dataset("dset2solidrev").set("revangle", 225);
    model.result().dataset("dset4solidrev").set("startangle", -90);
    model.result().dataset("dset4solidrev").set("revangle", 225);
    model.result().dataset("dset3solidrev").set("startangle", -90);
    model.result().dataset("dset3solidrev").set("revangle", 225);
    model.result().dataset("rev3").set("startangle", -90);
    model.result().dataset("rev3").set("revangle", 225);
    model.result().dataset("dset6solidrev").set("startangle", -90);
    model.result().dataset("dset6solidrev").set("revangle", 225);
    model.result("pg1").label("Electric Potential (es)");
    model.result("pg1").set("frametype", "spatial");
    model.result("pg1").set("showlegendsmaxmin", true);
    model.result("pg1").feature("surf1")
         .set("const", new String[][]{{"solid.refpntr", "0", "Reference point for moment computation, r-coordinate"}, {"solid.refpntphi", "0", "Reference point for moment computation, phi-coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z-coordinate"}});
    model.result("pg1").feature("surf1").set("colortable", "Dipole");
    model.result("pg1").feature("surf1").set("evaluationsettings", "parent");
    model.result("pg1").feature("surf1").set("resolution", "normal");
    model.result("pg1").feature("str1")
         .set("const", new String[][]{{"solid.refpntr", "0", "Reference point for moment computation, r-coordinate"}, {"solid.refpntphi", "0", "Reference point for moment computation, phi-coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z-coordinate"}});
    model.result("pg1").feature("str1").set("titletype", "none");
    model.result("pg1").feature("str1").set("posmethod", "uniform");
    model.result("pg1").feature("str1").set("udensity", 6.5);
    model.result("pg1").feature("str1").set("color", "custom");
    model.result("pg1").feature("str1")
         .set("customcolor", new double[]{0.3764705955982208, 0.3764705955982208, 0.3764705955982208});
    model.result("pg1").feature("str1").set("evaluationsettings", "parent");
    model.result("pg1").feature("str1").set("maxlen", 0.4);
    model.result("pg1").feature("str1").set("inheritplot", "surf1");
    model.result("pg1").feature("str1").set("inheritcolor", false);
    model.result("pg1").feature("str1").set("resolution", "normal");
    model.result("pg3").label("Electric Field (es)");
    model.result("pg3").set("frametype", "spatial");
    model.result("pg3").set("showlegendsmaxmin", true);
    model.result("pg3").feature("surf1")
         .set("const", new String[][]{{"solid.refpntr", "0", "Reference point for moment computation, r-coordinate"}, {"solid.refpntphi", "0", "Reference point for moment computation, phi-coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z-coordinate"}});
    model.result("pg3").feature("surf1").set("colortable", "Prism");
    model.result("pg3").feature("surf1").set("colortabletrans", "nonlinear");
    model.result("pg3").feature("surf1").set("colorcalibration", -0.8);
    model.result("pg3").feature("surf1").set("evaluationsettings", "parent");
    model.result("pg3").feature("surf1").set("resolution", "normal");
    model.result("pg3").feature("str1")
         .set("const", new String[][]{{"solid.refpntr", "0", "Reference point for moment computation, r-coordinate"}, {"solid.refpntphi", "0", "Reference point for moment computation, phi-coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z-coordinate"}});
    model.result("pg3").feature("str1").set("titletype", "none");
    model.result("pg3").feature("str1").set("posmethod", "uniform");
    model.result("pg3").feature("str1").set("udensity", 6.5);
    model.result("pg3").feature("str1").set("color", "custom");
    model.result("pg3").feature("str1")
         .set("customcolor", new double[]{0.3764705955982208, 0.3764705955982208, 0.3764705955982208});
    model.result("pg3").feature("str1").set("evaluationsettings", "parent");
    model.result("pg3").feature("str1").set("maxlen", 0.4);
    model.result("pg3").feature("str1").set("inheritplot", "surf1");
    model.result("pg3").feature("str1").set("inheritcolor", false);
    model.result("pg3").feature("str1").set("resolution", "normal");
    model.result("pg4").label("Stress (solid)");
    model.result("pg4").set("looplevel", new int[]{31, 5});
    model.result("pg4").set("frametype", "spatial");
    model.result("pg4").feature("surf1")
         .set("const", new String[][]{{"solid.refpntr", "0", "Reference point for moment computation, r-coordinate"}, {"solid.refpntphi", "0", "Reference point for moment computation, phi-coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z-coordinate"}});
    model.result("pg4").feature("surf1").set("colortable", "Prism");
    model.result("pg4").feature("surf1").set("threshold", "manual");
    model.result("pg4").feature("surf1").set("thresholdvalue", 0.2);
    model.result("pg4").feature("surf1").set("resolution", "normal");
    model.result("pg4").feature("surf1").feature("def").active(false);
    model.result("pg4").feature("surf1").feature("def").set("scale", 269592.32862264744);
    model.result("pg4").feature("surf1").feature("def").set("scaleactive", false);
    model.result("pg4").feature("surf2")
         .set("const", new String[][]{{"solid.refpntr", "0", "Reference point for moment computation, r-coordinate"}, {"solid.refpntphi", "0", "Reference point for moment computation, phi-coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z-coordinate"}});
    model.result("pg4").feature("surf2").set("coloring", "uniform");
    model.result("pg4").feature("surf2").set("color", "black");
    model.result("pg4").feature("surf2").set("wireframe", true);
    model.result("pg4").feature("surf2").set("threshold", "manual");
    model.result("pg4").feature("surf2").set("thresholdvalue", 0.2);
    model.result("pg4").feature("surf2").set("resolution", "normal");
    model.result("pg4").feature("surf2").feature("def").active(false);
    model.result("pg4").feature("surf2").feature("def").set("scale", 269592.32862264744);
    model.result("pg4").feature("surf2").feature("def").set("scaleactive", false);
    model.result("pg16").label("SV Distribution");
    model.result("pg16").set("looplevelinput", new String[]{"manual", "all"});
    model.result("pg16").set("looplevel", new int[]{41, 1});
    model.result("pg16").set("xlabel", "-z (mm)");
    model.result("pg16").set("ylabel", "von Mises stress (N/m<sup>2</sup>)");
    model.result("pg16").set("axislimits", true);
    model.result("pg16").set("xmin", -120.83500837520938);
    model.result("pg16").set("xmax", -80.16499162479062);
    model.result("pg16").set("ymin", -1808.777870064707);
    model.result("pg16").set("ymax", 100568.0495755977);
    model.result("pg16").set("xlabelactive", false);
    model.result("pg16").set("ylabelactive", false);
    model.result("pg16").feature("lngr1")
         .set("const", new String[][]{{"solid.refpntr", "0", "Reference point for moment computation, r-coordinate"}, {"solid.refpntphi", "0", "Reference point for moment computation, phi-coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z-coordinate"}});
    model.result("pg16").feature("lngr1").set("xdataexpr", "-z");
    model.result("pg16").feature("lngr1").set("xdataunit", "mm");
    model.result("pg16").feature("lngr1").set("xdatadescr", "-z");
    model.result("pg16").feature("lngr1").set("linewidth", "preference");
    model.result("pg16").feature("lngr1").set("evaluationsettings", "parent");
    model.result("pg16").feature("lngr1").set("resolution", "normal");
    model.result("pg5").label("Measurement");
    model.result("pg5").set("looplevelinput", new String[]{"all", "manual"});
    model.result("pg5")
         .set("looplevel", new String[]{"1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 92, 93, 94, 95, 96, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 123, 124, 125, 126, 127, 128, 129, 130, 131, 132, 133, 134, 135, 136, 137, 138, 139, 140, 141, 142, 143, 144, 145, 146, 147, 148, 149, 150, 151, 152, 153, 154, 155, 156, 157, 158, 159, 160, 161, 162, 163, 164, 165, 166, 167, 168, 169, 170, 171, 172, 173, 174, 175, 176, 177, 178, 179, 180, 181, 182, 183, 184, 185, 186, 187, 188, 189, 190, 191, 192, 193, 194, 195, 196, 197, 198, 199, 200, 201, 202, 203, 204, 205, 206, 207, 208, 209, 210, 211, 212, 213, 214, 215, 216, 217, 218, 219, 220, 221, 222, 223, 224, 225, 226, 227, 228, 229, 230, 231, 232, 233, 234, 235, 236, 237, 238, 239, 240, 241, 242, 243, 244, 245, 246, 247, 248, 249, 250, 251, 252, 253, 254, 255, 256, 257, 258, 259, 260, 261, 262, 263, 264, 265, 266, 267, 268, 269, 270, 271, 272, 273, 274, 275, 276, 277, 278, 279, 280, 281, 282, 283, 284, 285, 286, 287, 288, 289, 290, 291, 292, 293, 294, 295, 296, 297, 298, 299, 300, 301, 302, 303, 304, 305, 306, 307, 308, 309, 310, 311, 312, 313, 314, 315, 316, 317, 318, 319, 320, 321, 322, 323, 324, 325, 326, 327, 328, 329, 330, 331, 332, 333, 334, 335, 336, 337, 338, 339, 340, 341, 342, 343, 344, 345, 346, 347, 348, 349, 350, 351, 352, 353, 354, 355, 356, 357, 358, 359, 360, 361, 362, 363, 364, 365, 366, 367, 368, 369, 370, 371, 372, 373, 374, 375, 376, 377, 378, 379, 380, 381, 382, 383, 384, 385, 386, 387, 388, 389, 390, 391, 392, 393, 394, 395, 396, 397, 398, 399, 400, 401, 402, 403, 404, 405, 406, 407, 408, 409, 410, 411, 412, 413, 414, 415, 416, 417, 418, 419, 420, 421, 422, 423, 424, 425, 426, 427, 428, 429, 430, 431, 432, 433, 434, 435, 436, 437, 438, 439, 440, 441, 442, 443, 444, 445, 446, 447, 448, 449, 450, 451, 452, 453, 454, 455, 456, 457, 458, 459, 460, 461, 462, 463, 464, 465, 466, 467, 468, 469, 470, 471, 472, 473, 474, 475, 476, 477, 478, 479, 480, 481, 482, 483, 484, 485, 486, 487, 488, 489, 490, 491, 492, 493, 494, 495, 496, 497, 498, 499, 500, 501, 502, 503, 504, 505, 506, 507, 508, 509, 510, 511, 512, 513, 514, 515, 516, 517, 518, 519, 520, 521, 522, 523, 524, 525, 526, 527, 528, 529, 530, 531, 532, 533, 534, 535, 536, 537, 538, 539, 540, 541, 542, 543, 544, 545, 546, 547, 548, 549, 550, 551, 552, 553, 554, 555, 556, 557, 558, 559, 560, 561, 562, 563, 564, 565, 566, 567, 568, 569, 570, 571, 572, 573, 574, 575, 576, 577, 578, 579, 580, 581, 582, 583, 584, 585, 586, 587, 588, 589, 590, 591, 592, 593, 594, 595, 596, 597, 598, 599, 600, 601, 602, 603, 604, 605, 606, 607, 608, 609, 610, 611, 612, 613, 614, 615, 616, 617, 618, 619, 620, 621, 622, 623, 624, 625, 626, 627, 628, 629, 630, 631, 632, 633, 634, 635, 636, 637, 638, 639, 640, 641, 642, 643, 644, 645, 646, 647, 648, 649, 650, 651, 652, 653, 654, 655, 656, 657, 658, 659, 660, 661, 662, 663, 664, 665, 666, 667, 668, 669, 670, 671, 672, 673, 674, 675, 676, 677, 678, 679, 680, 681, 682, 683, 684, 685, 686, 687, 688, 689, 690, 691, 692, 693, 694, 695, 696, 697, 698, 699, 700, 701, 702, 703, 704, 705, 706, 707, 708, 709, 710, 711, 712, 713, 714, 715, 716, 717, 718, 719, 720, 721, 722, 723, 724, 725, 726, 727, 728, 729, 730, 731, 732, 733, 734, 735, 736, 737, 738, 739, 740, 741, 742, 743, 744, 745, 746, 747, 748, 749, 750, 751, 752, 753, 754, 755, 756, 757, 758, 759, 760, 761, 762, 763, 764, 765, 766, 767, 768, 769, 770, 771, 772, 773, 774, 775, 776, 777, 778, 779, 780, 781, 782, 783, 784, 785, 786, 787, 788, 789, 790, 791, 792, 793, 794, 795, 796, 797, 798, 799, 800, 801, 802, 803, 804, 805, 806, 807, 808, 809, 810, 811, 812, 813, 814, 815, 816, 817, 818, 819, 820, 821, 822, 823, 824, 825, 826, 827, 828, 829, 830, 831, 832, 833, 834, 835, 836, 837, 838, 839, 840, 841, 842, 843, 844, 845, 846, 847, 848, 849, 850, 851, 852, 853, 854, 855, 856, 857, 858, 859, 860, 861, 862, 863, 864, 865, 866, 867, 868, 869, 870, 871, 872, 873, 874, 875, 876, 877, 878, 879, 880, 881, 882, 883, 884, 885, 886, 887, 888, 889, 890, 891, 892, 893, 894, 895, 896, 897, 898, 899, 900, 901, 902, 903, 904, 905, 906, 907, 908, 909, 910, 911, 912, 913, 914, 915, 916, 917, 918, 919, 920, 921, 922, 923, 924, 925, 926, 927, 928, 929, 930, 931, 932, 933, 934, 935, 936, 937, 938, 939, 940, 941, 942, 943, 944, 945, 946, 947, 948, 949, 950, 951, 952, 953, 954, 955, 956, 957, 958, 959, 960, 961, 962, 963, 964, 965, 966, 967, 968, 969, 970, 971, 972, 973, 974, 975, 976, 977, 978, 979, 980, 981, 982, 983, 984, 985, 986, 987, 988, 989, 990, 991, 992, 993, 994, 995, 996, 997, 998, 999, 1000, 1001", "5"});
    model.result("pg5").set("xlabel", "Time (\u00b5s)");
    model.result("pg5").set("ylabel", "Terminal voltage (V)");
    model.result("pg5").set("axislimits", true);
    model.result("pg5").set("xmin", -1.2487425855908978);
    model.result("pg5").set("xmax", 101.24874258559088);
    model.result("pg5").set("ymin", -1.5506801236920515);
    model.result("pg5").set("ymax", 1.7413891409631943);
    model.result("pg5").set("xlabelactive", false);
    model.result("pg5").set("ylabelactive", false);
    model.result("pg5").feature("glob1")
         .set("const", new String[][]{{"solid.refpntr", "0", "Reference point for moment computation, r-coordinate"}, {"solid.refpntphi", "0", "Reference point for moment computation, phi-coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z-coordinate"}});
    model.result("pg5").feature("glob1").set("linewidth", "preference");
    model.result("pg6").label("Electric Potential (es) 1");
    model.result("pg6").set("looplevel", new String[]{"last", "3"});
    model.result("pg6").set("frametype", "spatial");
    model.result("pg6").set("showlegendsmaxmin", true);
    model.result("pg6").feature("surf1")
         .set("const", new String[][]{{"solid.refpntr", "0", "Reference point for moment computation, r-coordinate"}, {"solid.refpntphi", "0", "Reference point for moment computation, phi-coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z-coordinate"}});
    model.result("pg6").feature("surf1").set("colortable", "Dipole");
    model.result("pg6").feature("surf1").set("evaluationsettings", "parent");
    model.result("pg6").feature("surf1").set("resolution", "normal");
    model.result("pg6").feature("str1")
         .set("const", new String[][]{{"solid.refpntr", "0", "Reference point for moment computation, r-coordinate"}, {"solid.refpntphi", "0", "Reference point for moment computation, phi-coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z-coordinate"}});
    model.result("pg6").feature("str1").set("titletype", "none");
    model.result("pg6").feature("str1").set("posmethod", "uniform");
    model.result("pg6").feature("str1").set("udensity", 6.5);
    model.result("pg6").feature("str1").set("color", "custom");
    model.result("pg6").feature("str1")
         .set("customcolor", new double[]{0.3764705955982208, 0.3764705955982208, 0.3764705955982208});
    model.result("pg6").feature("str1").set("evaluationsettings", "parent");
    model.result("pg6").feature("str1").set("maxlen", 0.4);
    model.result("pg6").feature("str1").set("inheritplot", "surf1");
    model.result("pg6").feature("str1").set("inheritcolor", false);
    model.result("pg6").feature("str1").set("resolution", "normal");
    model.result("pg8").label("Electric Field (es) 1");
    model.result("pg8").set("looplevel", new String[]{"last", "3"});
    model.result("pg8").set("frametype", "spatial");
    model.result("pg8").set("showlegendsmaxmin", true);
    model.result("pg8").feature("surf1")
         .set("const", new String[][]{{"solid.refpntr", "0", "Reference point for moment computation, r-coordinate"}, {"solid.refpntphi", "0", "Reference point for moment computation, phi-coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z-coordinate"}});
    model.result("pg8").feature("surf1").set("colortable", "Prism");
    model.result("pg8").feature("surf1").set("colortabletrans", "nonlinear");
    model.result("pg8").feature("surf1").set("colorcalibration", -0.8);
    model.result("pg8").feature("surf1").set("evaluationsettings", "parent");
    model.result("pg8").feature("surf1").set("resolution", "normal");
    model.result("pg8").feature("str1")
         .set("const", new String[][]{{"solid.refpntr", "0", "Reference point for moment computation, r-coordinate"}, {"solid.refpntphi", "0", "Reference point for moment computation, phi-coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z-coordinate"}});
    model.result("pg8").feature("str1").set("titletype", "none");
    model.result("pg8").feature("str1").set("posmethod", "uniform");
    model.result("pg8").feature("str1").set("udensity", 6.5);
    model.result("pg8").feature("str1").set("color", "custom");
    model.result("pg8").feature("str1")
         .set("customcolor", new double[]{0.3764705955982208, 0.3764705955982208, 0.3764705955982208});
    model.result("pg8").feature("str1").set("evaluationsettings", "parent");
    model.result("pg8").feature("str1").set("maxlen", 0.4);
    model.result("pg8").feature("str1").set("inheritplot", "surf1");
    model.result("pg8").feature("str1").set("inheritcolor", false);
    model.result("pg8").feature("str1").set("resolution", "normal");
    model.result("pg9").label("Stress (solid) 1");
    model.result("pg9").set("looplevel", new String[]{"last", "3"});
    model.result("pg9").set("frametype", "spatial");
    model.result("pg9").feature("surf1")
         .set("const", new String[][]{{"solid.refpntr", "0", "Reference point for moment computation, r-coordinate"}, {"solid.refpntphi", "0", "Reference point for moment computation, phi-coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z-coordinate"}});
    model.result("pg9").feature("surf1").set("colortable", "Prism");
    model.result("pg9").feature("surf1").set("threshold", "manual");
    model.result("pg9").feature("surf1").set("thresholdvalue", 0.2);
    model.result("pg9").feature("surf1").set("resolution", "normal");
    model.result("pg9").feature("surf1").feature("def").set("scale", 108589.8562474181);
    model.result("pg9").feature("surf1").feature("def").set("scaleactive", false);
    model.result("pg10").label("Measurement 1");
    model.result("pg10").set("xlabel", "Time (\u00b5s)");
    model.result("pg10").set("ylabel", "Voltage at node v_2 (V)");
    model.result("pg10").set("xlabelactive", false);
    model.result("pg10").set("ylabelactive", false);
    model.result("pg10").feature("glob1")
         .set("const", new String[][]{{"solid.refpntr", "0", "Reference point for moment computation, r-coordinate"}, {"solid.refpntphi", "0", "Reference point for moment computation, phi-coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z-coordinate"}});
    model.result("pg10").feature("glob1").set("linewidth", "preference");
    model.result("pg11").label("Electric Potential (es) 2");
    model.result("pg11").set("looplevel", new String[]{"last", "2", "6"});
    model.result("pg11").set("frametype", "spatial");
    model.result("pg11").set("showlegendsmaxmin", true);
    model.result("pg11").feature("surf1")
         .set("const", new String[][]{{"solid.refpntr", "0", "Reference point for moment computation, r-coordinate"}, {"solid.refpntphi", "0", "Reference point for moment computation, phi-coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z-coordinate"}});
    model.result("pg11").feature("surf1").set("colortable", "Dipole");
    model.result("pg11").feature("surf1").set("evaluationsettings", "parent");
    model.result("pg11").feature("surf1").set("resolution", "normal");
    model.result("pg11").feature("str1")
         .set("const", new String[][]{{"solid.refpntr", "0", "Reference point for moment computation, r-coordinate"}, {"solid.refpntphi", "0", "Reference point for moment computation, phi-coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z-coordinate"}});
    model.result("pg11").feature("str1").set("titletype", "none");
    model.result("pg11").feature("str1").set("posmethod", "uniform");
    model.result("pg11").feature("str1").set("udensity", 6.5);
    model.result("pg11").feature("str1").set("color", "custom");
    model.result("pg11").feature("str1")
         .set("customcolor", new double[]{0.3764705955982208, 0.3764705955982208, 0.3764705955982208});
    model.result("pg11").feature("str1").set("evaluationsettings", "parent");
    model.result("pg11").feature("str1").set("maxlen", 0.4);
    model.result("pg11").feature("str1").set("inheritplot", "surf1");
    model.result("pg11").feature("str1").set("inheritcolor", false);
    model.result("pg11").feature("str1").set("resolution", "normal");
    model.result("pg13").label("Electric Field (es) 2");
    model.result("pg13").set("looplevel", new String[]{"last", "2", "6"});
    model.result("pg13").set("frametype", "spatial");
    model.result("pg13").set("showlegendsmaxmin", true);
    model.result("pg13").feature("surf1")
         .set("const", new String[][]{{"solid.refpntr", "0", "Reference point for moment computation, r-coordinate"}, {"solid.refpntphi", "0", "Reference point for moment computation, phi-coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z-coordinate"}});
    model.result("pg13").feature("surf1").set("colortable", "Prism");
    model.result("pg13").feature("surf1").set("colortabletrans", "nonlinear");
    model.result("pg13").feature("surf1").set("colorcalibration", -0.8);
    model.result("pg13").feature("surf1").set("evaluationsettings", "parent");
    model.result("pg13").feature("surf1").set("resolution", "normal");
    model.result("pg13").feature("str1")
         .set("const", new String[][]{{"solid.refpntr", "0", "Reference point for moment computation, r-coordinate"}, {"solid.refpntphi", "0", "Reference point for moment computation, phi-coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z-coordinate"}});
    model.result("pg13").feature("str1").set("titletype", "none");
    model.result("pg13").feature("str1").set("posmethod", "uniform");
    model.result("pg13").feature("str1").set("udensity", 6.5);
    model.result("pg13").feature("str1").set("color", "custom");
    model.result("pg13").feature("str1")
         .set("customcolor", new double[]{0.3764705955982208, 0.3764705955982208, 0.3764705955982208});
    model.result("pg13").feature("str1").set("evaluationsettings", "parent");
    model.result("pg13").feature("str1").set("maxlen", 0.4);
    model.result("pg13").feature("str1").set("inheritplot", "surf1");
    model.result("pg13").feature("str1").set("inheritcolor", false);
    model.result("pg13").feature("str1").set("resolution", "normal");
    model.result("pg14").label("Stress (solid) 2");
    model.result("pg14").set("looplevel", new String[]{"last", "2", "6"});
    model.result("pg14").set("frametype", "spatial");
    model.result("pg14").feature("surf1")
         .set("const", new String[][]{{"solid.refpntr", "0", "Reference point for moment computation, r-coordinate"}, {"solid.refpntphi", "0", "Reference point for moment computation, phi-coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z-coordinate"}});
    model.result("pg14").feature("surf1").set("colortable", "Prism");
    model.result("pg14").feature("surf1").set("threshold", "manual");
    model.result("pg14").feature("surf1").set("thresholdvalue", 0.2);
    model.result("pg14").feature("surf1").set("resolution", "normal");
    model.result("pg14").feature("surf1").feature("def").set("scale", 452111.04125306685);
    model.result("pg14").feature("surf1").feature("def").set("scaleactive", false);
    model.result("pg15").label("Measurement 2");
    model.result("pg15").set("looplevelinput", new String[]{"all", "manual", "manual"});
    model.result("pg15")
         .set("looplevel", new String[]{"1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 92, 93, 94, 95, 96, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 123, 124, 125, 126, 127, 128, 129, 130, 131, 132, 133, 134, 135, 136, 137, 138, 139, 140, 141, 142, 143, 144, 145, 146, 147, 148, 149, 150, 151, 152, 153, 154, 155, 156, 157, 158, 159, 160, 161, 162, 163, 164, 165, 166, 167, 168, 169, 170, 171, 172, 173, 174, 175, 176, 177, 178, 179, 180, 181, 182, 183, 184, 185, 186, 187, 188, 189, 190, 191, 192, 193, 194, 195, 196, 197, 198, 199, 200, 201, 202, 203, 204, 205, 206, 207, 208, 209, 210, 211, 212, 213, 214, 215, 216, 217, 218, 219, 220, 221, 222, 223, 224, 225, 226, 227, 228, 229, 230, 231, 232, 233, 234, 235, 236, 237, 238, 239, 240, 241, 242, 243, 244, 245, 246, 247, 248, 249, 250, 251, 252, 253, 254, 255, 256, 257, 258, 259, 260, 261, 262, 263, 264, 265, 266, 267, 268, 269, 270, 271, 272, 273, 274, 275, 276, 277, 278, 279, 280, 281, 282, 283, 284, 285, 286, 287, 288, 289, 290, 291, 292, 293, 294, 295, 296, 297, 298, 299, 300, 301, 302, 303, 304, 305, 306, 307, 308, 309, 310, 311, 312, 313, 314, 315, 316, 317, 318, 319, 320, 321, 322, 323, 324, 325, 326, 327, 328, 329, 330, 331, 332, 333, 334, 335, 336, 337, 338, 339, 340, 341, 342, 343, 344, 345, 346, 347, 348, 349, 350, 351, 352, 353, 354, 355, 356, 357, 358, 359, 360, 361, 362, 363, 364, 365, 366, 367, 368, 369, 370, 371, 372, 373, 374, 375, 376, 377, 378, 379, 380, 381, 382, 383, 384, 385, 386, 387, 388, 389, 390, 391, 392, 393, 394, 395, 396, 397, 398, 399, 400, 401, 402, 403, 404, 405, 406, 407, 408, 409, 410, 411, 412, 413, 414, 415, 416, 417, 418, 419, 420, 421, 422, 423, 424, 425, 426, 427, 428, 429, 430, 431, 432, 433, 434, 435, 436, 437, 438, 439, 440, 441, 442, 443, 444, 445, 446, 447, 448, 449, 450, 451, 452, 453, 454, 455, 456, 457, 458, 459, 460, 461, 462, 463, 464, 465, 466, 467, 468, 469, 470, 471, 472, 473, 474, 475, 476, 477, 478, 479, 480, 481, 482, 483, 484, 485, 486, 487, 488, 489, 490, 491, 492, 493, 494, 495, 496, 497, 498, 499, 500, 501", "1, 2", "1"});
    model.result("pg15").set("xlabel", "Time (\u00b5s)");
    model.result("pg15").set("ylabel", "Voltage at node v_2 (V)");
    model.result("pg15").set("xlabelactive", false);
    model.result("pg15").set("ylabelactive", false);
    model.result("pg15").feature("glob1")
         .set("const", new String[][]{{"solid.refpntr", "0", "Reference point for moment computation, r-coordinate"}, {"solid.refpntphi", "0", "Reference point for moment computation, phi-coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z-coordinate"}});
    model.result("pg15").feature("glob1").set("linewidth", "preference");
    model.result().export("plot1").set("plotgroup", "pg16");
    model.result().export("plot1").set("plot", "lngr1");
    model.result().export("plot1").set("exporttype", "vtu");
    model.result().export("plot1")
         .set("filename", "C:\\0. Users\\YandexDisk\\\u041a\u043e\u043c\u043f\u044c\u044e\u0442\u0435\u0440 DESKTOP-6OBKD3F\\Work\\\u0424\u0438\u0437\u0442\u0435\u0445\\3. \u041a\u0430\u0444\u0435\u0434\u0440\u0430\\\u041a\u0443\u0440\u0441 \u041f\u0440\u0438\u043c\u0435\u043d\u0435\u043d\u0438\u0435 \u0440\u0430\u0441\u0447\u0435\u0442\u043d\u044b\u0445 \u043f\u0430\u043a\u0435\u0442\u043e\u0432 \u0434\u043b\u044f \u0440\u0435\u0448\u0435\u043d\u0438\u044f \u043a\u043e\u043c\u043f\u043b\u0435\u043a\u0441\u043d\u044b\u0445 \u0444\u0438\u0437\u0438\u0447\u0435\u0441\u043a\u0438\u0445 \u0437\u0430\u0434\u0430\u0447\\\u041c\u0430\u0442\u0435\u0440\u0438\u0430\u043b\u044b \u043a\u0443\u0440\u0441\u0430\\\u041c\u043e\u0434\u0435\u043b\u0438 \u0434\u043b\u044f \u043a\u0443\u0440\u0441\u0430\\\u0417\u0430\u0434\u0430\u0447\u0430 3\\Task3_Stress_Distribution_Over_Central_Line_vs_Mesh_Size_4_us.vtu");
    model.result().export("plot2").set("plotgroup", "pg5");
    model.result().export("plot2").set("plot", "glob1");
    model.result().export("plot2").set("exporttype", "vtu");
    model.result().export("plot2")
         .set("filename", "C:\\0. Users\\YandexDisk\\\u041a\u043e\u043c\u043f\u044c\u044e\u0442\u0435\u0440 DESKTOP-6OBKD3F\\Work\\\u0424\u0438\u0437\u0442\u0435\u0445\\3. \u041a\u0430\u0444\u0435\u0434\u0440\u0430\\\u041a\u0443\u0440\u0441 \u041f\u0440\u0438\u043c\u0435\u043d\u0435\u043d\u0438\u0435 \u0440\u0430\u0441\u0447\u0435\u0442\u043d\u044b\u0445 \u043f\u0430\u043a\u0435\u0442\u043e\u0432 \u0434\u043b\u044f \u0440\u0435\u0448\u0435\u043d\u0438\u044f \u043a\u043e\u043c\u043f\u043b\u0435\u043a\u0441\u043d\u044b\u0445 \u0444\u0438\u0437\u0438\u0447\u0435\u0441\u043a\u0438\u0445 \u0437\u0430\u0434\u0430\u0447\\\u041c\u0430\u0442\u0435\u0440\u0438\u0430\u043b\u044b \u043a\u0443\u0440\u0441\u0430\\\u041c\u043e\u0434\u0435\u043b\u0438 \u0434\u043b\u044f \u043a\u0443\u0440\u0441\u0430\\\u0417\u0430\u0434\u0430\u0447\u0430 3\\T3 Model Data\\Task3_Output_Voltage_Main.vtu");

    return model;
  }

  public static void main(String[] args) {
    Model model = run();
    run2(model);
  }

}
