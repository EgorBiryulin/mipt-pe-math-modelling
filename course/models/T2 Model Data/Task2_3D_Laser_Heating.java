/*
 * Heating.java
 */

import com.comsol.model.*;
import com.comsol.model.util.*;

/** Model exported on Dec 16 2026, 15:23 by COMSOL 6.4.0.293. */
public class Heating {

  public static Model run() {
    Model model = ModelUtil.create("Model");

    model
         .modelPath("C:\\0. Users\\YandexDisk\\\u041a\u043e\u043c\u043f\u044c\u044e\u0442\u0435\u0440 DESKTOP-6OBKD3F\\Work\\\u0424\u0438\u0437\u0442\u0435\u0445\\3. \u041a\u0430\u0444\u0435\u0434\u0440\u0430\\\u041a\u0443\u0440\u0441 \u041f\u0440\u0438\u043c\u0435\u043d\u0435\u043d\u0438\u0435 \u0440\u0430\u0441\u0447\u0435\u0442\u043d\u044b\u0445 \u043f\u0430\u043a\u0435\u0442\u043e\u0432 \u0434\u043b\u044f \u0440\u0435\u0448\u0435\u043d\u0438\u044f \u043a\u043e\u043c\u043f\u043b\u0435\u043a\u0441\u043d\u044b\u0445 \u0444\u0438\u0437\u0438\u0447\u0435\u0441\u043a\u0438\u0445 \u0437\u0430\u0434\u0430\u0447\\\u041c\u0430\u0442\u0435\u0440\u0438\u0430\u043b\u044b \u043a\u0443\u0440\u0441\u0430\\\u041c\u043e\u0434\u0435\u043b\u0438 \u0434\u043b\u044f \u043a\u0443\u0440\u0441\u0430\\\u0417\u0430\u0434\u0430\u0447\u0430 2");

    model.label("3D Laser Heating.mph");

    model.param()
         .set("base_block_width", "100[mm]", "\u0428\u0438\u0440\u0438\u043d\u0430 \u043c\u0438\u0448\u0435\u043d\u0438");
    model.param()
         .set("base_block_depth", "300[mm]", "\u0413\u043b\u0443\u0431\u0438\u043d\u0430 \u043c\u0438\u0448\u0435\u043d\u0438");
    model.param()
         .set("base_block_height", "6[mm]", "\u0412\u044b\u0441\u043e\u0442\u0430 \u043c\u0438\u0448\u0435\u043d\u0438");
    model.param()
         .set("center_block_width", "60[mm]", "\u0428\u0438\u0440\u0438\u043d\u0430 \u0444\u0440\u0430\u0433\u043c\u0435\u043d\u0442\u0430");
    model.param()
         .set("center_block_depth", "260[mm]", "\u0413\u043b\u0443\u0431\u0438\u043d\u0430 \u0444\u0440\u0430\u0433\u043c\u0435\u043d\u0442\u0430");
    model.param()
         .set("center_block_height", "2[mm]", "\u0412\u044b\u0441\u043e\u0442\u0430 \u0444\u0440\u0430\u0433\u043c\u0435\u043d\u0442\u0430");
    model.param().group().create("par4");
    model.param("par4")
         .set("material_temperature", "300[K]", "\u041d\u0430\u0447\u0430\u043b\u044c\u043d\u0430\u044f \u0442\u0435\u043c\u043f\u0435\u0440\u0430\u0442\u0443\u0440\u0430 \u043c\u0438\u0448\u0435\u043d\u0438");
    model.param().group().create("par2");
    model.param("par2")
         .set("laser_power", "5[kW]", "\u041c\u043e\u0449\u043d\u043e\u0441\u0442\u044c \u043b\u0430\u0437\u0435\u0440\u043d\u043e\u0433\u043e \u0438\u0437\u043b\u0443\u0447\u0435\u043d\u0438\u044f");
    model.param("par2")
         .set("laser_duration", "1[s]", "\u0414\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c \u043b\u0430\u0437\u0435\u0440\u043d\u043e\u0433\u043e \u0438\u0437\u043b\u0443\u0447\u0435\u043d\u0438\u044f");
    model.param("par2")
         .set("laser_gauss_standard_deviation", "5[mm]", "\u0425\u0430\u0440\u0430\u043a\u0442\u0435\u0440\u043d\u0430\u044f \u0448\u0438\u0440\u0438\u043d\u0430 \u043e\u0431\u043b\u0430\u0441\u0442\u0438 \u043d\u0430\u0433\u0440\u0435\u0432\u0430");
    model.param("par2")
         .set("laser_power_growth", "0.25[s]", "\u0414\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c \u0440\u043e\u0441\u0442\u0430 \u043c\u043e\u0449\u043d\u043e\u0441\u0442\u0438 \u0438\u0437\u043b\u0443\u0447\u0435\u043d\u0438\u044f");
    model.param("par2")
         .set("laser_power_decrease", "0.1[s]", "\u0414\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c \u043f\u0430\u0434\u0435\u043d\u0438\u044f \u043c\u043e\u0449\u043d\u043e\u0441\u0442\u0438 \u0438\u0437\u043b\u0443\u0447\u0435\u043d\u0438\u044f");
    model.param().group().create("par3");
    model.param("par3")
         .set("calculation_end_time", "1[s]", "\u0412\u0440\u0435\u043c\u044f \u0440\u0430\u0441\u0447\u0435\u0442\u0430");
    model.param("par3")
         .set("thermal_cond_mult", "1", "\u041c\u043d\u043e\u0436\u0438\u0442\u0435\u043b\u044c \u043a\u043e\u044d\u0444\u0444\u0438\u0446\u0438\u0435\u043d\u0442\u0430 \u0442\u0435\u043f\u043b\u043e\u043f\u0440\u043e\u0432\u043e\u0434\u043d\u043e\u0441\u0442\u0438");
    model.param().label("Geometry parameters");
    model.param("par4").label("IS & BC");
    model.param("par2").label("Laser beam parameters");
    model.param("par3").label("Calculation parameters");

    model.component().create("comp1", true);

    model.component("comp1").geom().create("geom1", 3);

    model.result().table().create("tbl1", "Table");
    model.result().table().create("tbl2", "Table");
    model.result().table().create("tbl3", "Table");
    model.result().table().create("evl3", "Table");
    model.result().table().create("tbl4", "Table");

    model.func().create("step1", "Step");
    model.func().create("an1", "Analytic");
    model.func().create("an2", "Analytic");
    model.func().create("an3", "Analytic");
    model.func().create("int1", "Interpolation");
    model.func().create("int2", "Interpolation");
    model.func().create("int3", "Interpolation");
    model.func("step1").set("location", 0.5);
    model.func("step1").set("smooth", 1);
    model.func("an1").label("laser_beam_x");
    model.func("an1").set("funcname", "laser_beam_x");
    model.func("an1").set("expr", "50");
    model.func("an1").set("args", new String[]{"t"});
    model.func("an1").set("fununit", "mm");
    model.func("an1").set("argunit", new String[]{"s"});
    model.func("an1").set("plotargs", new String[][]{{"t", "0", "1"}});
    model.func("an2").label("laser_beam_y");
    model.func("an2").set("funcname", "laser_beam_y");
    model.func("an2").set("expr", "50+t*200[1/s]");
    model.func("an2").set("args", new String[]{"t"});
    model.func("an2").set("fununit", "mm");
    model.func("an2").set("argunit", new String[]{"s"});
    model.func("an2").set("plotargs", new String[][]{{"t", "0", "1"}});
    model.func("an3").label("laser_power");
    model.func("an3").set("funcname", "laser_power");
    model.func("an3")
         .set("expr", "laser_power*step1(t/laser_power_growth)*step1((laser_duration-t)/laser_power_decrease)");
    model.func("an3").set("args", new String[]{"t"});
    model.func("an3").set("fununit", "W");
    model.func("an3").set("argunit", new String[]{"s"});
    model.func("an3").set("plotargs", new String[][]{{"t", "0", "1"}});
    model.func("int1").label("fe_density");
    model.func("int1").set("funcname", "fe_dencity");
    model.func("int1")
         .set("table", new String[][]{{"300", "7.87"}, 
         {"400", "7.84"}, 
         {"500", "7.81"}, 
         {"600", "7.77"}, 
         {"700", "7.73"}, 
         {"800", "7.70"}, 
         {"900", "7.66"}, 
         {"1000", "7.62"}, 
         {"1100", "7.59"}, 
         {"1800", "7.04"}});
    model.func("int1").set("interp", "piecewisecubic");
    model.func("int1").set("extrap", "linear");
    model.func("int1").set("fununit", new String[]{"g * cm^-3"});
    model.func("int1").set("argunit", new String[]{"K"});
    model.func("int2").label("fe_c_p");
    model.func("int2").set("funcname", "fe_c_p");
    model.func("int2")
         .set("table", new String[][]{{"100", "216"}, 
         {"200", "385"}, 
         {"300", "450"}, 
         {"400", "491"}, 
         {"500", "531"}, 
         {"600", "573"}, 
         {"700", "620"}, 
         {"800", "679"}, 
         {"900", "773"}, 
         {"1000", "975"}, 
         {"1100", "794"}, 
         {"1200", "607"}, 
         {"1400", "640"}, 
         {"1600", "673"}, 
         {"1800", "799"}});
    model.func("int2").set("interp", "piecewisecubic");
    model.func("int2").set("extrap", "linear");
    model.func("int2").set("fununit", new String[]{"J * kg^-1 * K^-1"});
    model.func("int2").set("argunit", new String[]{"K"});
    model.func("int3").label("fe_therm_cond");
    model.func("int3").set("funcname", "fe_therm_cond");
    model.func("int3")
         .set("table", new String[][]{{"300", "79.9"}, 
         {"400", "69.4"}, 
         {"500", "61.8"}, 
         {"600", "55.1"}, 
         {"700", "48.7"}, 
         {"800", "42.7"}, 
         {"900", "37.2"}, 
         {"1000", "32"}, 
         {"1100", "30.2"}, 
         {"1200", "29"}, 
         {"1400", "31.5"}, 
         {"1600", "34"}, 
         {"1800", "35"}});
    model.func("int3").set("interp", "piecewisecubic");
    model.func("int3").set("extrap", "linear");
    model.func("int3").set("fununit", new String[]{"W * m^-1 * K^-1"});
    model.func("int3").set("argunit", new String[]{"K"});

    model.component("comp1").mesh().create("mesh1");

    model.component("comp1").geom("geom1").lengthUnit("mm");
    model.component("comp1").geom("geom1").geomRep("cadps");
    model.component("comp1").geom("geom1").designBooleans(false);
    model.component("comp1").geom("geom1").create("blk1", "Block");
    model.component("comp1").geom("geom1").feature("blk1")
         .set("size", new String[]{"base_block_width/2", "base_block_depth", "base_block_height"});
    model.component("comp1").geom("geom1").feature("blk1").set("pos", new String[]{"0", "0", "-base_block_height"});
    model.component("comp1").geom("geom1").create("blk2", "Block");
    model.component("comp1").geom("geom1").feature("blk2")
         .set("size", new String[]{"center_block_width/2", "center_block_depth", "center_block_height"});
    model.component("comp1").geom("geom1").feature("blk2")
         .set("pos", new String[]{"(base_block_width-center_block_width)/2", "(base_block_depth-center_block_depth)/2", "-center_block_height"});
    model.component("comp1").geom("geom1").create("dif1", "Difference");
    model.component("comp1").geom("geom1").feature("dif1").set("keepsubtract", true);
    model.component("comp1").geom("geom1").feature("dif1").selection("input").set("blk1");
    model.component("comp1").geom("geom1").feature("dif1").selection("input2").set("blk2");
    model.component("comp1").geom("geom1").run();

    model.component("comp1").view("view1").clip().create("plane1", "ClipPlane");
    model.view().create("view2", 2);

    model.component("comp1").material().create("mat2", "Common");
    model.component("comp1").material("mat2").selection().set(1, 2);

    model.component("comp1").physics().create("ht", "HeatTransfer", "geom1");
    model.component("comp1").physics("ht").create("dbp1", "DepositedBeamPower", 2);
    model.component("comp1").physics("ht").feature("dbp1").selection().set(4, 9);
    model.component("comp1").physics("ht").create("temp1", "TemperatureBoundary", 2);
    model.component("comp1").physics("ht").feature("temp1").selection().set(3);
    model.component("comp1").physics("ht").create("sym1", "Symmetry", 2);
    model.component("comp1").physics("ht").feature("sym1").selection().set(11, 12);

    model.component("comp1").mesh("mesh1").create("map1", "Map");
    model.component("comp1").mesh("mesh1").create("swe1", "Sweep");
    model.component("comp1").mesh("mesh1").create("ftet1", "FreeTet");
    model.component("comp1").mesh("mesh1").feature("map1").selection().set(9);
    model.component("comp1").mesh("mesh1").feature("map1").create("dis1", "Distribution");
    model.component("comp1").mesh("mesh1").feature("map1").create("dis2", "Distribution");
    model.component("comp1").mesh("mesh1").feature("map1").feature("dis1").selection().set(12, 22);
    model.component("comp1").mesh("mesh1").feature("map1").feature("dis2").selection().set(13, 16);
    model.component("comp1").mesh("mesh1").feature("swe1").selection().geom("geom1", 3);
    model.component("comp1").mesh("mesh1").feature("swe1").selection().set(2);
    model.component("comp1").mesh("mesh1").feature("swe1").create("dis3", "Distribution");

    model.result().table("tbl1").comments("Volume Integration 1");
    model.result().table("tbl2").comments("Surface Integration 2");
    model.result().table("tbl3").comments("Volume Maximum 1");
    model.result().table("evl3").label("Evaluation 3D");
    model.result().table("evl3").comments("Interactive 3D values");
    model.result().table("tbl4").comments("Volume Maximum 2");

    model.component("comp1").view("view1").set("scenelight", false);
    model.component("comp1").view("view1").set("clippingactive", false);
    model.component("comp1").view("view1").clip("plane1").set("translationamount", 3.6);
    model.component("comp1").view("view1").clip("plane1")
         .set("position", new double[]{50, -34.085384368896484, -15.495437622070312});
    model.component("comp1").view("view1").clip("plane1")
         .set("orientationaxes", new double[][]{{-1, 0, 0}, {0, -1, 0}, {0, 0, 1}});

    model.component("comp1").material("mat2").label("User Fe");
    model.component("comp1").material("mat2").propertyGroup("def")
         .set("heatcapacity", "fe_c_p(T)+(250[kJ/kg]/(sqrt(2*pi)*10[K]))*exp(-0.5*((T-1810[K])/10[K])^2)");
    model.component("comp1").material("mat2").propertyGroup("def").set("density", "fe_dencity(T)");
    model.component("comp1").material("mat2").propertyGroup("def")
         .set("thermalconductivity", new String[]{"thermal_cond_mult*fe_therm_cond(T)", "0", "0", "0", "thermal_cond_mult*fe_therm_cond(T)", "0", "0", "0", "thermal_cond_mult*fe_therm_cond(T)"});

    model.component("comp1").physics("ht").feature("init1").set("Tinit", "material_temperature");
    model.component("comp1").physics("ht").feature("dbp1").set("e", new int[][]{{0}, {0}, {-1}});
    model.component("comp1").physics("ht").feature("dbp1").set("P0", "laser_power(t)");
    model.component("comp1").physics("ht").feature("dbp1")
         .set("O", new String[][]{{"laser_beam_x(t)"}, {"laser_beam_y(t)"}, {"50[mm]"}});
    model.component("comp1").physics("ht").feature("dbp1").set("sigma", "laser_gauss_standard_deviation");
    model.component("comp1").physics("ht").feature("temp1").set("T0", "material_temperature");

    model.component("comp1").mesh("mesh1").feature("map1").set("smoothcontrol", true);
    model.component("comp1").mesh("mesh1").feature("map1").feature("dis1").set("numelem", 104);
    model.component("comp1").mesh("mesh1").feature("map1").feature("dis2").set("numelem", 12);
    model.component("comp1").mesh("mesh1").feature("swe1").feature("dis3").label("Distribution 1");
    model.component("comp1").mesh("mesh1").feature("ftet1").set("smoothcontrol", true);
    model.component("comp1").mesh("mesh1").run();

    model.study().create("std1");
    model.study("std1").create("param", "Parametric");
    model.study("std1").create("time", "Transient");
    model.study().create("std2");
    model.study("std2").create("param", "Parametric");
    model.study("std2").create("time", "Transient");
    model.study().create("std3");
    model.study("std3").create("param", "Parametric");
    model.study("std3").create("time", "Transient");

    model.batch().create("p1", "Parametric");
    model.batch("p1").create("so1", "Solutionseq");
    model.batch("p1").study("std1");

    model.sol().create("sol1");
    model.sol("sol1").attach("std1");
    model.sol("sol1").create("st1", "StudyStep");
    model.sol("sol1").create("v1", "Variables");
    model.sol("sol1").create("t1", "Time");
    model.sol("sol1").feature("t1").create("fc1", "FullyCoupled");
    model.sol("sol1").feature("t1").create("d1", "Direct");
    model.sol("sol1").feature("t1").create("i1", "Iterative");
    model.sol("sol1").feature("t1").feature("i1").create("mg1", "Multigrid");
    model.sol("sol1").feature("t1").feature("i1").feature("mg1").feature("pr").create("so1", "SOR");
    model.sol("sol1").feature("t1").feature("i1").feature("mg1").feature("po").create("so1", "SOR");
    model.sol("sol1").feature("t1").feature("i1").feature("mg1").feature("cs").create("d1", "Direct");
    model.sol("sol1").feature("t1").feature().remove("fcDef");
    model.sol().create("sol2");
    model.sol("sol2").study("std1");
    model.sol("sol2").label("Parametric Solutions 1");
    model.sol().create("sol6");
    model.sol("sol6").attach("std2");
    model.sol("sol6").create("st1", "StudyStep");
    model.sol("sol6").create("v1", "Variables");
    model.sol("sol6").create("t1", "Time");
    model.sol("sol6").feature("t1").create("fc1", "FullyCoupled");
    model.sol("sol6").feature("t1").create("d1", "Direct");
    model.sol("sol6").feature("t1").create("i1", "Iterative");
    model.sol("sol6").feature("t1").feature("i1").create("mg1", "Multigrid");
    model.sol("sol6").feature("t1").feature("i1").feature("mg1").feature("pr").create("so1", "SOR");
    model.sol("sol6").feature("t1").feature("i1").feature("mg1").feature("po").create("so1", "SOR");
    model.sol("sol6").feature("t1").feature("i1").feature("mg1").feature("cs").create("d1", "Direct");
    model.sol("sol6").feature("t1").feature().remove("fcDef");
    model.sol().create("sol7");
    model.sol("sol7").study("std2");
    model.sol("sol7").label("Parametric Solutions 2");
    model.sol().create("sol11");
    model.sol("sol11").attach("std3");
    model.sol("sol11").create("st1", "StudyStep");
    model.sol("sol11").create("v1", "Variables");
    model.sol("sol11").create("t1", "Time");
    model.sol("sol11").feature("t1").create("fc1", "FullyCoupled");
    model.sol("sol11").feature("t1").create("d1", "Direct");
    model.sol("sol11").feature("t1").create("i1", "Iterative");
    model.sol("sol11").feature("t1").feature("i1").create("mg1", "Multigrid");
    model.sol("sol11").feature("t1").feature("i1").feature("mg1").feature("pr").create("so1", "SOR");
    model.sol("sol11").feature("t1").feature("i1").feature("mg1").feature("po").create("so1", "SOR");
    model.sol("sol11").feature("t1").feature("i1").feature("mg1").feature("cs").create("d1", "Direct");
    model.sol("sol11").feature("t1").feature().remove("fcDef");
    model.sol().create("sol12");
    model.sol("sol12").study("std3");
    model.sol("sol12").label("Parametric Solutions 3");

    model.result().dataset().create("edg1", "Edge3D");
    model.result().dataset("edg1").set("data", "dset6");
    model.result().dataset("edg1").selection().set(22);
    model.result().numerical().create("int1", "IntVolume");
    model.result().numerical().create("int2", "IntSurface");
    model.result().numerical().create("max1", "MaxVolume");
    model.result().numerical().create("max2", "MaxVolume");
    model.result().numerical("int1").set("data", "dset6");
    model.result().numerical("int1").selection().set(1, 2);
    model.result().numerical("int2").set("data", "dset6");
    model.result().numerical("int2").selection().set(3);
    model.result().numerical("max1").set("data", "dset2");
    model.result().numerical("max1").selection().set(2);
    model.result().numerical("max2").set("data", "dset6");
    model.result().numerical("max2").selection().set(2);
    model.result().create("pg3", "PlotGroup3D");
    model.result().create("pg4", "PlotGroup3D");
    model.result().create("pg5", "PlotGroup3D");
    model.result().create("pg2", "PlotGroup1D");
    model.result("pg3").set("data", "dset2");
    model.result("pg3").create("vol1", "Volume");
    model.result("pg4").set("data", "dset4");
    model.result("pg4").create("vol1", "Volume");
    model.result("pg5").set("data", "dset6");
    model.result("pg5").create("vol1", "Volume");
    model.result("pg5").create("iso1", "Isosurface");
    model.result("pg2").set("data", "dset6");
    model.result("pg2").create("tblp1", "Table");
    model.result("pg2").create("tblp2", "Table");
    model.result("pg2").create("glob1", "Global");
    model.result("pg2").feature("glob1").set("expr", new String[]{"timeint(0, t, laser_power(t))"});
    model.result().export().create("plot1", "Plot");
    model.result().export().create("data1", "Data");

    model.nodeGroup().create("grp1", "GlobalDefinitions");
    model.nodeGroup("grp1").set("type", "func");
    model.nodeGroup("grp1").placeAfter(null);
    model.nodeGroup().create("grp2", "GlobalDefinitions");
    model.nodeGroup("grp2").set("type", "func");
    model.nodeGroup().move("grp2", 1);
    model.nodeGroup("grp2").placeAfter(null);

    model.study("std1").feature("param").set("pname", new String[]{"thermal_cond_mult"});
    model.study("std1").feature("param").set("plistarr", new String[]{"{0.1, 1, 10}"});
    model.study("std1").feature("param").set("punit", new String[]{"1"});
    model.study("std1").feature("time").set("tlist", "range(0,0.1,calculation_end_time)");
    model.study("std2").feature("param").set("pname", new String[]{"laser_power"});
    model.study("std2").feature("param").set("plistarr", new String[]{"{13.75, 14, 14.25}"});
    model.study("std2").feature("param").set("punit", new String[]{"kW"});
    model.study("std2").feature("time").set("tlist", "range(0,0.1,0.3)");
    model.study("std3").feature("param").set("pname", new String[]{"laser_power"});
    model.study("std3").feature("param").set("plistarr", new int[]{15});
    model.study("std3").feature("param").set("punit", new String[]{"kW"});
    model.study("std3").feature("time").set("tlist", "range(0,0.025,calculation_end_time)");

    model.batch("p1").set("control", "param");
    model.batch("p1").set("pname", new String[]{"thermal_cond_mult"});
    model.batch("p1").set("plistarr", new String[]{"{0.1, 1, 10}"});
    model.batch("p1").set("punit", new String[]{"1"});
    model.batch("p1").set("err", true);
    model.batch("p1").feature("so1").set("seq", "sol1");
    model.batch("p1").feature("so1").set("psol", "sol2");
    model.batch("p1").feature("so1")
         .set("param", new String[]{"\"thermal_cond_mult\",\"0.1\"", "\"thermal_cond_mult\",\"1\"", "\"thermal_cond_mult\",\"10\""});
    model.batch("p1").attach("std1");

    model.study("std2").createAutoSequences("jobs");

    model.batch("p2").feature("so1").set("psol", "sol7");

    model.study("std3").createAutoSequences("jobs");

    model.batch("p3").feature("so1").set("psol", "sol12");

    model.sol("sol1").feature("st1").label("Compile Equations: Time Dependent");
    model.sol("sol1").feature("v1").label("Dependent Variables 1.1");
    model.sol("sol1").feature("v1")
         .set("clist", new String[]{"{range(0[s], 0.1[s], calculation_end_time)}", "0.01[s]"});
    model.sol("sol1").feature("t1").label("Time-Dependent Solver 1.1");
    model.sol("sol1").feature("t1").set("tlist", "range(0,0.1,calculation_end_time)");
    model.sol("sol1").feature("t1").set("tstepsbdf", "manual");
    model.sol("sol1").feature("t1").set("estrat", "exclude");
    model.sol("sol1").feature("t1").feature("dDef").label("Direct 2");
    model.sol("sol1").feature("t1").feature("aDef").label("Advanced 1");
    model.sol("sol1").feature("t1").feature("fc1").label("Fully Coupled 1.1");
    model.sol("sol1").feature("t1").feature("fc1").set("linsolver", "d1");
    model.sol("sol1").feature("t1").feature("fc1").set("jtech", "once");
    model.sol("sol1").feature("t1").feature("fc1").set("stabacc", "aacc");
    model.sol("sol1").feature("t1").feature("fc1").set("aaccdim", 5);
    model.sol("sol1").feature("t1").feature("fc1").set("aaccmix", 0.9);
    model.sol("sol1").feature("t1").feature("fc1").set("aaccdelay", 1);
    model.sol("sol1").feature("t1").feature("fc1").set("damp", "0.9");
    model.sol("sol1").feature("t1").feature("d1").label("Direct, heat transfer variables (ht)");
    model.sol("sol1").feature("t1").feature("d1").set("linsolver", "pardiso");
    model.sol("sol1").feature("t1").feature("d1").set("pivotperturb", 1.0E-13);
    model.sol("sol1").feature("t1").feature("i1").label("AMG, heat transfer variables (ht)");
    model.sol("sol1").feature("t1").feature("i1").set("rhob", 20);
    model.sol("sol1").feature("t1").feature("i1").feature("ilDef").label("Incomplete LU 1");
    model.sol("sol1").feature("t1").feature("i1").feature("mg1").label("Multigrid 1.1");
    model.sol("sol1").feature("t1").feature("i1").feature("mg1").set("prefun", "saamg");
    model.sol("sol1").feature("t1").feature("i1").feature("mg1").set("maxcoarsedof", 50000);
    model.sol("sol1").feature("t1").feature("i1").feature("mg1").set("saamgcompwise", true);
    model.sol("sol1").feature("t1").feature("i1").feature("mg1").set("usesmooth", false);
    model.sol("sol1").feature("t1").feature("i1").feature("mg1").feature("pr").label("Presmoother 1");
    model.sol("sol1").feature("t1").feature("i1").feature("mg1").feature("pr").feature("soDef").label("SOR 2");
    model.sol("sol1").feature("t1").feature("i1").feature("mg1").feature("pr").feature("so1").label("SOR 1.1");
    model.sol("sol1").feature("t1").feature("i1").feature("mg1").feature("pr").feature("so1").set("relax", 0.9);
    model.sol("sol1").feature("t1").feature("i1").feature("mg1").feature("po").label("Postsmoother 1");
    model.sol("sol1").feature("t1").feature("i1").feature("mg1").feature("po").feature("soDef").label("SOR 2");
    model.sol("sol1").feature("t1").feature("i1").feature("mg1").feature("po").feature("so1").label("SOR 1.1");
    model.sol("sol1").feature("t1").feature("i1").feature("mg1").feature("po").feature("so1").set("relax", 0.9);
    model.sol("sol1").feature("t1").feature("i1").feature("mg1").feature("cs").label("Coarse Solver 1");
    model.sol("sol1").feature("t1").feature("i1").feature("mg1").feature("cs").feature("dDef").label("Direct 2");
    model.sol("sol1").feature("t1").feature("i1").feature("mg1").feature("cs").feature("d1").label("Direct 1.1");
    model.sol("sol1").feature("t1").feature("i1").feature("mg1").feature("cs").feature("d1")
         .set("linsolver", "pardiso");
    model.sol("sol1").feature("t1").feature("i1").feature("mg1").feature("cs").feature("d1")
         .set("pivotperturb", 1.0E-13);

    model.study("std1").runNoGen();

    model.sol("sol6").feature("st1").label("Compile Equations: Time Dependent");
    model.sol("sol6").feature("v1").label("Dependent Variables 1.1");
    model.sol("sol6").feature("v1").set("clist", new String[]{"{range(0, 0.1, 0.3)}[s]", "0.01[s]"});
    model.sol("sol6").feature("t1").label("Time-Dependent Solver 1.1");
    model.sol("sol6").feature("t1").set("tlist", "range(0,0.1,0.3)");
    model.sol("sol6").feature("t1").set("tstepsbdf", "manual");
    model.sol("sol6").feature("t1").set("estrat", "exclude");
    model.sol("sol6").feature("t1").feature("dDef").label("Direct 2");
    model.sol("sol6").feature("t1").feature("aDef").label("Advanced 1");
    model.sol("sol6").feature("t1").feature("fc1").label("Fully Coupled 1.1");
    model.sol("sol6").feature("t1").feature("fc1").set("linsolver", "d1");
    model.sol("sol6").feature("t1").feature("fc1").set("jtech", "once");
    model.sol("sol6").feature("t1").feature("fc1").set("stabacc", "aacc");
    model.sol("sol6").feature("t1").feature("fc1").set("aaccdim", 5);
    model.sol("sol6").feature("t1").feature("fc1").set("aaccmix", 0.9);
    model.sol("sol6").feature("t1").feature("fc1").set("aaccdelay", 1);
    model.sol("sol6").feature("t1").feature("fc1").set("damp", "0.9");
    model.sol("sol6").feature("t1").feature("d1").label("Direct, heat transfer variables (ht)");
    model.sol("sol6").feature("t1").feature("d1").set("linsolver", "pardiso");
    model.sol("sol6").feature("t1").feature("d1").set("pivotperturb", 1.0E-13);
    model.sol("sol6").feature("t1").feature("i1").label("AMG, heat transfer variables (ht)");
    model.sol("sol6").feature("t1").feature("i1").set("rhob", 20);
    model.sol("sol6").feature("t1").feature("i1").feature("ilDef").label("Incomplete LU 1");
    model.sol("sol6").feature("t1").feature("i1").feature("mg1").label("Multigrid 1.1");
    model.sol("sol6").feature("t1").feature("i1").feature("mg1").set("prefun", "saamg");
    model.sol("sol6").feature("t1").feature("i1").feature("mg1").set("maxcoarsedof", 50000);
    model.sol("sol6").feature("t1").feature("i1").feature("mg1").set("saamgcompwise", true);
    model.sol("sol6").feature("t1").feature("i1").feature("mg1").set("usesmooth", false);
    model.sol("sol6").feature("t1").feature("i1").feature("mg1").feature("pr").label("Presmoother 1");
    model.sol("sol6").feature("t1").feature("i1").feature("mg1").feature("pr").feature("soDef").label("SOR 2");
    model.sol("sol6").feature("t1").feature("i1").feature("mg1").feature("pr").feature("so1").label("SOR 1.1");
    model.sol("sol6").feature("t1").feature("i1").feature("mg1").feature("pr").feature("so1").set("relax", 0.9);
    model.sol("sol6").feature("t1").feature("i1").feature("mg1").feature("po").label("Postsmoother 1");
    model.sol("sol6").feature("t1").feature("i1").feature("mg1").feature("po").feature("soDef").label("SOR 2");
    model.sol("sol6").feature("t1").feature("i1").feature("mg1").feature("po").feature("so1").label("SOR 1.1");
    model.sol("sol6").feature("t1").feature("i1").feature("mg1").feature("po").feature("so1").set("relax", 0.9);
    model.sol("sol6").feature("t1").feature("i1").feature("mg1").feature("cs").label("Coarse Solver 1");
    model.sol("sol6").feature("t1").feature("i1").feature("mg1").feature("cs").feature("dDef").label("Direct 2");
    model.sol("sol6").feature("t1").feature("i1").feature("mg1").feature("cs").feature("d1").label("Direct 1.1");
    model.sol("sol6").feature("t1").feature("i1").feature("mg1").feature("cs").feature("d1")
         .set("linsolver", "pardiso");
    model.sol("sol6").feature("t1").feature("i1").feature("mg1").feature("cs").feature("d1")
         .set("pivotperturb", 1.0E-13);

    model.study("std2").runNoGen();

    model.sol("sol11").feature("st1").label("Compile Equations: Time Dependent");
    model.sol("sol11").feature("v1").label("Dependent Variables 1.1");
    model.sol("sol11").feature("v1")
         .set("clist", new String[]{"{range(0[s], 0.025[s], calculation_end_time)}", "0.0025[s]"});
    model.sol("sol11").feature("t1").label("Time-Dependent Solver 1.1");
    model.sol("sol11").feature("t1").set("tlist", "range(0,0.025,calculation_end_time)");
    model.sol("sol11").feature("t1").set("tstepsbdf", "manual");
    model.sol("sol11").feature("t1").set("timestepbdf", "0.0025");
    model.sol("sol11").feature("t1").set("estrat", "exclude");
    model.sol("sol11").feature("t1").feature("dDef").label("Direct 2");
    model.sol("sol11").feature("t1").feature("aDef").label("Advanced 1");
    model.sol("sol11").feature("t1").feature("fc1").label("Fully Coupled 1.1");
    model.sol("sol11").feature("t1").feature("fc1").set("linsolver", "d1");
    model.sol("sol11").feature("t1").feature("fc1").set("jtech", "once");
    model.sol("sol11").feature("t1").feature("fc1").set("stabacc", "aacc");
    model.sol("sol11").feature("t1").feature("fc1").set("aaccdim", 5);
    model.sol("sol11").feature("t1").feature("fc1").set("aaccmix", 0.9);
    model.sol("sol11").feature("t1").feature("fc1").set("aaccdelay", 1);
    model.sol("sol11").feature("t1").feature("fc1").set("damp", "0.9");
    model.sol("sol11").feature("t1").feature("d1").label("Direct, heat transfer variables (ht)");
    model.sol("sol11").feature("t1").feature("d1").set("linsolver", "pardiso");
    model.sol("sol11").feature("t1").feature("d1").set("pivotperturb", 1.0E-13);
    model.sol("sol11").feature("t1").feature("i1").label("AMG, heat transfer variables (ht)");
    model.sol("sol11").feature("t1").feature("i1").set("rhob", 20);
    model.sol("sol11").feature("t1").feature("i1").feature("ilDef").label("Incomplete LU 1");
    model.sol("sol11").feature("t1").feature("i1").feature("mg1").label("Multigrid 1.1");
    model.sol("sol11").feature("t1").feature("i1").feature("mg1").set("prefun", "saamg");
    model.sol("sol11").feature("t1").feature("i1").feature("mg1").set("maxcoarsedof", 50000);
    model.sol("sol11").feature("t1").feature("i1").feature("mg1").set("saamgcompwise", true);
    model.sol("sol11").feature("t1").feature("i1").feature("mg1").set("usesmooth", false);
    model.sol("sol11").feature("t1").feature("i1").feature("mg1").feature("pr").label("Presmoother 1");
    model.sol("sol11").feature("t1").feature("i1").feature("mg1").feature("pr").feature("soDef").label("SOR 2");
    model.sol("sol11").feature("t1").feature("i1").feature("mg1").feature("pr").feature("so1").label("SOR 1.1");
    model.sol("sol11").feature("t1").feature("i1").feature("mg1").feature("pr").feature("so1").set("relax", 0.9);

    return model;
  }

  public static Model run2(Model model) {
    model.sol("sol11").feature("t1").feature("i1").feature("mg1").feature("po").label("Postsmoother 1");
    model.sol("sol11").feature("t1").feature("i1").feature("mg1").feature("po").feature("soDef").label("SOR 2");
    model.sol("sol11").feature("t1").feature("i1").feature("mg1").feature("po").feature("so1").label("SOR 1.1");
    model.sol("sol11").feature("t1").feature("i1").feature("mg1").feature("po").feature("so1").set("relax", 0.9);
    model.sol("sol11").feature("t1").feature("i1").feature("mg1").feature("cs").label("Coarse Solver 1");
    model.sol("sol11").feature("t1").feature("i1").feature("mg1").feature("cs").feature("dDef").label("Direct 2");
    model.sol("sol11").feature("t1").feature("i1").feature("mg1").feature("cs").feature("d1").label("Direct 1.1");
    model.sol("sol11").feature("t1").feature("i1").feature("mg1").feature("cs").feature("d1")
         .set("linsolver", "pardiso");
    model.sol("sol11").feature("t1").feature("i1").feature("mg1").feature("cs").feature("d1")
         .set("pivotperturb", 1.0E-13);

    model.study("std3").runNoGen();

    model.result().numerical("int1").set("table", "tbl1");
    model.result().numerical("int1").set("expr", new String[]{"ht.Ei*ht.rho-at(0, ht.Ei*ht.rho)", ""});
    model.result().numerical("int1").set("unit", new String[]{"J", ""});
    model.result().numerical("int1").set("descr", new String[]{"", ""});
    model.result().numerical("int1").set("method", "integration");
    model.result().numerical("int1").set("intorder", 1);
    model.result().numerical("int1").set("intorderactive", true);
    model.result().numerical("int2").set("table", "tbl2");
    model.result().numerical("int2").set("expr", new String[]{"timeint(0, t, ht.ntflux)"});
    model.result().numerical("int2").set("unit", new String[]{"N*m"});
    model.result().numerical("int2").set("descr", new String[]{""});
    model.result().numerical("max1").set("looplevelinput", new String[]{"manual", "all"});
    model.result().numerical("max1").set("looplevel", new String[]{"7", "1, 2, 3"});
    model.result().numerical("max1").set("table", "tbl3");
    model.result().numerical("max2").set("looplevelinput", new String[]{"all", "manual"});
    model.result().numerical("max2").set("table", "tbl4");
    model.result().numerical("max2").set("expr", new String[]{"abs(z)*(T>1800[K])", "abs(y)*(T>1800[K])"});
    model.result().numerical("max2").set("unit", new String[]{"mm", "mm"});
    model.result().numerical("max2").set("descr", new String[]{"Temperature", ""});
    model.result().numerical("int1").setResult();
    model.result().numerical("int2").setResult();
    model.result().numerical("max1").setResult();
    model.result().numerical("max2").setResult();
    model.result("pg3").label("Temperature (ht)");
    model.result("pg3").set("looplevel", new int[]{1, 1});
    model.result("pg3").set("smooth", "internal");
    model.result("pg3").feature("vol1").set("colortable", "HeatCameraLight");
    model.result("pg3").feature("vol1").set("smooth", "internal");
    model.result("pg3").feature("vol1").set("resolution", "normal");
    model.result("pg4").label("Temperature (ht) 1");
    model.result("pg4").set("smooth", "internal");
    model.result("pg4").feature("vol1").set("colortable", "HeatCameraLight");
    model.result("pg4").feature("vol1").set("smooth", "internal");
    model.result("pg4").feature("vol1").set("resolution", "normal");
    model.result("pg5").label("Temperature (ht) 2");
    model.result("pg5").set("looplevel", new int[]{25, 1});
    model.result("pg5").set("smooth", "internal");
    model.result("pg5").feature("vol1").set("colortable", "HeatCameraLight");
    model.result("pg5").feature("vol1").set("smooth", "internal");
    model.result("pg5").feature("vol1").set("resolution", "normal");
    model.result("pg5").feature("iso1").set("levelmethod", "levels");
    model.result("pg5").feature("iso1").set("levels", 1800);
    model.result("pg5").feature("iso1").set("evaluationsettings", "parent");
    model.result("pg5").feature("iso1").set("resolution", "normal");
    model.result("pg2").label("Heat Balance");
    model.result("pg2").set("xlabel", "Time (s)");
    model.result("pg2").set("ylabel", "timeint(0, t, ht.ntflux) (N*m)");
    model.result("pg2").set("showlegends", false);
    model.result("pg2").set("smooth", "internal");
    model.result("pg2").set("xlabelactive", false);
    model.result("pg2").set("ylabelactive", false);
    model.result("pg2").feature("tblp1").label("Body Volume Energy Integral");
    model.result("pg2").feature("tblp1").set("xaxisdata", 2);
    model.result("pg2").feature("tblp1").set("plotcolumninput", "manual");
    model.result("pg2").feature("tblp1").set("linewidth", 3);
    model.result("pg2").feature("tblp1").set("linewidthslider", 3);
    model.result("pg2").feature("tblp1").set("linemarker", "diamond");
    model.result("pg2").feature("tblp1").set("markers", 11);
    model.result("pg2").feature("tblp2").label("Heat Loss Throught Boundary");
    model.result("pg2").feature("tblp2").set("table", "tbl2");
    model.result("pg2").feature("tblp2").set("xaxisdata", 2);
    model.result("pg2").feature("tblp2").set("plotcolumninput", "manual");
    model.result("pg2").feature("tblp2").set("linewidth", 3);
    model.result("pg2").feature("tblp2").set("linewidthslider", 3);
    model.result("pg2").feature("tblp2").set("linemarker", "point");
    model.result("pg2").feature("tblp2").set("markers", 11);
    model.result("pg2").feature("glob1").label("Ext Power Integral");
    model.result("pg2").feature("glob1").set("descr", new String[]{"Time integral"});
    model.result("pg2").feature("glob1").set("linewidth", 3);
    model.result("pg2").feature("glob1").set("linewidthslider", 3);
    model.result().export("plot1").set("plotgroup", "pg2");
    model.result().export("plot1").set("plot", "tblp2");
    model.result().export("plot1").set("exporttype", "vtu");
    model.result().export("plot1")
         .set("filename", "C:\\0. Users\\YandexDisk\\\u041a\u043e\u043c\u043f\u044c\u044e\u0442\u0435\u0440 DESKTOP-6OBKD3F\\Work\\\u0424\u0438\u0437\u0442\u0435\u0445\\3. \u041a\u0430\u0444\u0435\u0434\u0440\u0430\\\u041a\u0443\u0440\u0441 \u041f\u0440\u0438\u043c\u0435\u043d\u0435\u043d\u0438\u0435 \u0440\u0430\u0441\u0447\u0435\u0442\u043d\u044b\u0445 \u043f\u0430\u043a\u0435\u0442\u043e\u0432 \u0434\u043b\u044f \u0440\u0435\u0448\u0435\u043d\u0438\u044f \u043a\u043e\u043c\u043f\u043b\u0435\u043a\u0441\u043d\u044b\u0445 \u0444\u0438\u0437\u0438\u0447\u0435\u0441\u043a\u0438\u0445 \u0437\u0430\u0434\u0430\u0447\\\u041c\u0430\u0442\u0435\u0440\u0438\u0430\u043b\u044b \u043a\u0443\u0440\u0441\u0430\\\u041c\u043e\u0434\u0435\u043b\u0438 \u0434\u043b\u044f \u043a\u0443\u0440\u0441\u0430\\\u0417\u0430\u0434\u0430\u0447\u0430 2\\Task2_Energy_Balance_Heat_Loss_Throught_Boundary.vtu");
    model.result().export("data1").set("data", "edg1");
    model.result().export("data1").set("looplevelinput", new String[]{"all", "manual"});
    model.result().export("data1")
         .set("looplevel", new String[]{"1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41", "1"});
    model.result().export("data1").set("exporttype", "vtu");
    model.result().export("data1")
         .set("filename", "C:\\0. Users\\YandexDisk\\\u041a\u043e\u043c\u043f\u044c\u044e\u0442\u0435\u0440 DESKTOP-6OBKD3F\\Work\\\u0424\u0438\u0437\u0442\u0435\u0445\\3. \u041a\u0430\u0444\u0435\u0434\u0440\u0430\\\u041a\u0443\u0440\u0441 \u041f\u0440\u0438\u043c\u0435\u043d\u0435\u043d\u0438\u0435 \u0440\u0430\u0441\u0447\u0435\u0442\u043d\u044b\u0445 \u043f\u0430\u043a\u0435\u0442\u043e\u0432 \u0434\u043b\u044f \u0440\u0435\u0448\u0435\u043d\u0438\u044f \u043a\u043e\u043c\u043f\u043b\u0435\u043a\u0441\u043d\u044b\u0445 \u0444\u0438\u0437\u0438\u0447\u0435\u0441\u043a\u0438\u0445 \u0437\u0430\u0434\u0430\u0447\\\u041c\u0430\u0442\u0435\u0440\u0438\u0430\u043b\u044b \u043a\u0443\u0440\u0441\u0430\\\u041c\u043e\u0434\u0435\u043b\u0438 \u0434\u043b\u044f \u043a\u0443\u0440\u0441\u0430\\\u0417\u0430\u0434\u0430\u0447\u0430 2\\Task2_Central_Line_Temperature_All_Time_15kW.vtu");

    model.nodeGroup("grp1").label("Laser beam functions");
    model.nodeGroup("grp1").add("func", "step1");
    model.nodeGroup("grp1").add("func", "an1");
    model.nodeGroup("grp1").add("func", "an2");
    model.nodeGroup("grp1").add("func", "an3");
    model.nodeGroup("grp2").label("Material parameters");
    model.nodeGroup("grp2").add("func", "int1");
    model.nodeGroup("grp2").add("func", "int2");
    model.nodeGroup("grp2").add("func", "int3");

    return model;
  }

  public static void main(String[] args) {
    Model model = run();
    run2(model);
  }

}
