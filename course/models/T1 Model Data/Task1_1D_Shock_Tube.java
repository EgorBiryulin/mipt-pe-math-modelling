/*
 * Task1_1D_Shock_Tube.java
 */

import com.comsol.model.*;
import com.comsol.model.util.*;

/** Model exported on Dec 16 2026, 13:28 by COMSOL 6.4.0.293. */
public class Task1_1D_Shock_Tube {

  public static Model run() {
    Model model = ModelUtil.create("Model");

    model
         .modelPath("C:\\0. Users\\YandexDisk\\\u041a\u043e\u043c\u043f\u044c\u044e\u0442\u0435\u0440 DESKTOP-6OBKD3F\\Work\\\u0424\u0438\u0437\u0442\u0435\u0445\\3. \u041a\u0430\u0444\u0435\u0434\u0440\u0430\\\u041a\u0443\u0440\u0441 \u041f\u0440\u0438\u043c\u0435\u043d\u0435\u043d\u0438\u0435 \u0440\u0430\u0441\u0447\u0435\u0442\u043d\u044b\u0445 \u043f\u0430\u043a\u0435\u0442\u043e\u0432 \u0434\u043b\u044f \u0440\u0435\u0448\u0435\u043d\u0438\u044f \u043a\u043e\u043c\u043f\u043b\u0435\u043a\u0441\u043d\u044b\u0445 \u0444\u0438\u0437\u0438\u0447\u0435\u0441\u043a\u0438\u0445 \u0437\u0430\u0434\u0430\u0447\\\u041c\u0430\u0442\u0435\u0440\u0438\u0430\u043b\u044b \u043a\u0443\u0440\u0441\u0430\\\u041c\u043e\u0434\u0435\u043b\u0438 \u0434\u043b\u044f \u043a\u0443\u0440\u0441\u0430\\\u0417\u0430\u0434\u0430\u0447\u0430 1");

    model.label("1D Shock Tube.mph");

    model.param()
         .set("tube_length", "1[m]", "\u0414\u043b\u0438\u043d\u0430 \u0443\u0434\u0430\u0440\u043d\u043e\u0439 \u0442\u0440\u0443\u0431\u044b");
    model.param()
         .set("gap_position", "0.5[m]", "\u041d\u0430\u0447\u0430\u043b\u044c\u043d\u043e\u0435 \u043f\u043e\u043b\u043e\u0436\u0435\u043d\u0438\u0435 \u0440\u0430\u0437\u0440\u044b\u0432\u0430");
    model.param()
         .set("p_max", "2[atm]", "\u0414\u0430\u0432\u043b\u0435\u043d\u0438\u0435 \u0432 \u0441\u0435\u043a\u0446\u0438\u0438 \u0432\u044b\u0441\u043e\u043a\u043e\u0433\u043e \u0434\u0430\u0432\u043b\u0435\u043d\u0438\u044f");
    model.param()
         .set("p_min", "1[atm]", "\u0414\u0430\u0432\u043b\u0435\u043d\u0438\u0435 \u0432 \u0441\u0435\u043a\u0446\u0438\u0438 \u043d\u0438\u0437\u043a\u043e\u0433\u043e \u0434\u0430\u0432\u043b\u0435\u043d\u0438\u044f");
    model.param()
         .set("end_time", "0.001[s]", "\u0412\u0440\u0435\u043c\u044f \u0440\u0430\u0441\u0447\u0435\u0442\u0430");

    model.component().create("comp1", true);

    model.component("comp1").geom().create("geom1", 1);

    model.component("comp1").mesh().create("mesh1");
    model.component("comp1").mesh().create("mesh12");
    model.component("comp1").mesh().create("mesh13");
    model.component("comp1").mesh().create("mesh14");
    model.component("comp1").mesh().create("mesh15");
    model.component("comp1").mesh().create("mesh16");
    model.component("comp1").mesh().create("mesh17");
    model.component("comp1").mesh().create("mesh18");
    model.component("comp1").mesh().create("mesh19");
    model.component("comp1").mesh().create("mesh20");
    model.component("comp1").mesh().create("mesh21");
    model.component("comp1").mesh().create("mesh22");
    model.component("comp1").mesh().create("mesh23");

    model.component("comp1").geom("geom1").create("i1", "Interval");
    model.component("comp1").geom("geom1").feature("i1").set("coord", new String[]{"0", "tube_length"});
    model.component("comp1").geom("geom1").run();
    model.component("comp1").geom("geom1").run("fin");

    model.component("comp1").material().create("mat1", "Common");
    model.component("comp1").material("mat1").propertyGroup("def").func().create("eta", "Piecewise");
    model.component("comp1").material("mat1").propertyGroup("def").func().create("Cp", "Piecewise");
    model.component("comp1").material("mat1").propertyGroup("def").func().create("rho", "Analytic");
    model.component("comp1").material("mat1").propertyGroup("def").func().create("k", "Piecewise");
    model.component("comp1").material("mat1").propertyGroup("def").func().create("cs", "Analytic");
    model.component("comp1").material("mat1").propertyGroup("def").func().create("an1", "Analytic");
    model.component("comp1").material("mat1").propertyGroup("def").func().create("an2", "Analytic");
    model.component("comp1").material("mat1").propertyGroup()
         .create("RefractiveIndex", "RefractiveIndex", "Refractive index");
    model.component("comp1").material("mat1").propertyGroup()
         .create("NonlinearModel", "NonlinearModel", "Nonlinear model");
    model.component("comp1").material("mat1").propertyGroup().create("idealGas", "idealGas", "Ideal gas");
    model.component("comp1").material("mat1").propertyGroup("idealGas").func().create("Cp", "Piecewise");

    model.component("comp1").physics().create("cee", "CompressibleEulerEquationsTimeExplicit", "geom1");

    model.component("comp1").mesh("mesh1").create("edg1", "Edge");
    model.component("comp1").mesh("mesh12").create("edg1", "Edge");
    model.component("comp1").mesh("mesh23").create("edg1", "Edge");

    model.component("comp1").view("view1").axis().set("xmin", -0.42578938603401184);
    model.component("comp1").view("view1").axis().set("xmax", 1.8750554323196411);

    model.component("comp1").material("mat1").label("Air");
    model.component("comp1").material("mat1").set("family", "air");
    model.component("comp1").material("mat1").propertyGroup("def").func("eta").set("arg", "T");
    model.component("comp1").material("mat1").propertyGroup("def").func("eta")
         .set("pieces", new String[][]{{"200.0", "1600.0", "-8.38278E-7+8.35717342E-8*T^1-7.69429583E-11*T^2+4.6437266E-14*T^3-1.06585607E-17*T^4"}});
    model.component("comp1").material("mat1").propertyGroup("def").func("eta").set("argunit", "K");
    model.component("comp1").material("mat1").propertyGroup("def").func("eta").set("fununit", "Pa*s");
    model.component("comp1").material("mat1").propertyGroup("def").func("Cp").set("arg", "T");
    model.component("comp1").material("mat1").propertyGroup("def").func("Cp")
         .set("pieces", new String[][]{{"200.0", "1600.0", "1047.63657-0.372589265*T^1+9.45304214E-4*T^2-6.02409443E-7*T^3+1.2858961E-10*T^4"}});
    model.component("comp1").material("mat1").propertyGroup("def").func("Cp").set("argunit", "K");
    model.component("comp1").material("mat1").propertyGroup("def").func("Cp").set("fununit", "J/(kg*K)");
    model.component("comp1").material("mat1").propertyGroup("def").func("rho")
         .set("expr", "pA*0.02897/R_const[K*mol/J]/T");
    model.component("comp1").material("mat1").propertyGroup("def").func("rho").set("args", new String[]{"pA", "T"});
    model.component("comp1").material("mat1").propertyGroup("def").func("rho").set("fununit", "kg/m^3");
    model.component("comp1").material("mat1").propertyGroup("def").func("rho")
         .set("argunit", new String[]{"Pa", "K"});
    model.component("comp1").material("mat1").propertyGroup("def").func("rho")
         .set("plotaxis", new String[]{"off", "on"});
    model.component("comp1").material("mat1").propertyGroup("def").func("rho")
         .set("plotfixedvalue", new String[]{"101325", "273.15"});
    model.component("comp1").material("mat1").propertyGroup("def").func("rho")
         .set("plotargs", new String[][]{{"pA", "101325", "101325"}, {"T", "273.15", "293.15"}});
    model.component("comp1").material("mat1").propertyGroup("def").func("k").set("arg", "T");
    model.component("comp1").material("mat1").propertyGroup("def").func("k")
         .set("pieces", new String[][]{{"200.0", "1600.0", "-0.00227583562+1.15480022E-4*T^1-7.90252856E-8*T^2+4.11702505E-11*T^3-7.43864331E-15*T^4"}});
    model.component("comp1").material("mat1").propertyGroup("def").func("k").set("argunit", "K");
    model.component("comp1").material("mat1").propertyGroup("def").func("k").set("fununit", "W/(m*K)");
    model.component("comp1").material("mat1").propertyGroup("def").func("cs")
         .set("expr", "sqrt(1.4*R_const[K*mol/J]/0.02897*T)");
    model.component("comp1").material("mat1").propertyGroup("def").func("cs").set("args", new String[]{"T"});
    model.component("comp1").material("mat1").propertyGroup("def").func("cs").set("fununit", "m/s");
    model.component("comp1").material("mat1").propertyGroup("def").func("cs").set("argunit", new String[]{"K"});
    model.component("comp1").material("mat1").propertyGroup("def").func("cs")
         .set("plotfixedvalue", new String[]{"273.15"});
    model.component("comp1").material("mat1").propertyGroup("def").func("cs")
         .set("plotargs", new String[][]{{"T", "273.15", "373.15"}});
    model.component("comp1").material("mat1").propertyGroup("def").func("an1").set("funcname", "alpha_p");
    model.component("comp1").material("mat1").propertyGroup("def").func("an1")
         .set("expr", "-1/rho(pA,T)*d(rho(pA,T),T)");
    model.component("comp1").material("mat1").propertyGroup("def").func("an1").set("args", new String[]{"pA", "T"});
    model.component("comp1").material("mat1").propertyGroup("def").func("an1").set("fununit", "1/K");
    model.component("comp1").material("mat1").propertyGroup("def").func("an1")
         .set("argunit", new String[]{"Pa", "K"});
    model.component("comp1").material("mat1").propertyGroup("def").func("an1")
         .set("plotaxis", new String[]{"off", "on"});
    model.component("comp1").material("mat1").propertyGroup("def").func("an1")
         .set("plotfixedvalue", new String[]{"101325", "273.15"});
    model.component("comp1").material("mat1").propertyGroup("def").func("an1")
         .set("plotargs", new String[][]{{"pA", "101325", "101325"}, {"T", "273.15", "373.15"}});
    model.component("comp1").material("mat1").propertyGroup("def").func("an2").set("funcname", "muB");
    model.component("comp1").material("mat1").propertyGroup("def").func("an2").set("expr", "0.6*eta(T)");
    model.component("comp1").material("mat1").propertyGroup("def").func("an2").set("args", new String[]{"T"});
    model.component("comp1").material("mat1").propertyGroup("def").func("an2").set("fununit", "Pa*s");
    model.component("comp1").material("mat1").propertyGroup("def").func("an2").set("argunit", new String[]{"K"});
    model.component("comp1").material("mat1").propertyGroup("def").func("an2")
         .set("plotfixedvalue", new String[]{"200"});
    model.component("comp1").material("mat1").propertyGroup("def").func("an2")
         .set("plotargs", new String[][]{{"T", "200", "1600"}});
    model.component("comp1").material("mat1").propertyGroup("def").set("thermalexpansioncoefficient", "");
    model.component("comp1").material("mat1").propertyGroup("def").set("molarmass", "");
    model.component("comp1").material("mat1").propertyGroup("def").set("bulkviscosity", "");
    model.component("comp1").material("mat1").propertyGroup("def")
         .set("thermalexpansioncoefficient", new String[]{"alpha_p(pA,T)", "0", "0", "0", "alpha_p(pA,T)", "0", "0", "0", "alpha_p(pA,T)"});
    model.component("comp1").material("mat1").propertyGroup("def").set("molarmass", "0.02897[kg/mol]");
    model.component("comp1").material("mat1").propertyGroup("def").set("bulkviscosity", "muB(T)");
    model.component("comp1").material("mat1").propertyGroup("def")
         .set("relpermeability", new String[]{"1", "0", "0", "0", "1", "0", "0", "0", "1"});
    model.component("comp1").material("mat1").propertyGroup("def")
         .set("relpermittivity", new String[]{"1", "0", "0", "0", "1", "0", "0", "0", "1"});
    model.component("comp1").material("mat1").propertyGroup("def").set("dynamicviscosity", "eta(T)");
    model.component("comp1").material("mat1").propertyGroup("def").set("ratioofspecificheat", "1.4");
    model.component("comp1").material("mat1").propertyGroup("def")
         .set("electricconductivity", new String[]{"0[S/m]", "0", "0", "0", "0[S/m]", "0", "0", "0", "0[S/m]"});
    model.component("comp1").material("mat1").propertyGroup("def").set("heatcapacity", "Cp(T)");
    model.component("comp1").material("mat1").propertyGroup("def").set("density", "rho(pA,T)");
    model.component("comp1").material("mat1").propertyGroup("def")
         .set("thermalconductivity", new String[]{"k(T)", "0", "0", "0", "k(T)", "0", "0", "0", "k(T)"});
    model.component("comp1").material("mat1").propertyGroup("def").set("soundspeed", "cs(T)");
    model.component("comp1").material("mat1").propertyGroup("def").addInput("temperature");
    model.component("comp1").material("mat1").propertyGroup("def").addInput("pressure");
    model.component("comp1").material("mat1").propertyGroup("RefractiveIndex")
         .set("n", new String[]{"1", "0", "0", "0", "1", "0", "0", "0", "1"});
    model.component("comp1").material("mat1").propertyGroup("NonlinearModel").set("BA", "def.gamma-1");
    model.component("comp1").material("mat1").propertyGroup("idealGas").func("Cp").label("Piecewise 2");
    model.component("comp1").material("mat1").propertyGroup("idealGas").func("Cp").set("arg", "T");
    model.component("comp1").material("mat1").propertyGroup("idealGas").func("Cp")
         .set("pieces", new String[][]{{"200.0", "1600.0", "1047.63657-0.372589265*T^1+9.45304214E-4*T^2-6.02409443E-7*T^3+1.2858961E-10*T^4"}});
    model.component("comp1").material("mat1").propertyGroup("idealGas").func("Cp").set("argunit", "K");
    model.component("comp1").material("mat1").propertyGroup("idealGas").func("Cp").set("fununit", "J/(kg*K)");
    model.component("comp1").material("mat1").propertyGroup("idealGas").set("Rs", "R_const/Mn");
    model.component("comp1").material("mat1").propertyGroup("idealGas").set("heatcapacity", "Cp(T)");
    model.component("comp1").material("mat1").propertyGroup("idealGas").set("ratioofspecificheat", "1.4");
    model.component("comp1").material("mat1").propertyGroup("idealGas").set("molarmass", "0.02897[kg/mol]");
    model.component("comp1").material("mat1").propertyGroup("idealGas").addInput("temperature");
    model.component("comp1").material("mat1").propertyGroup("idealGas").addInput("pressure");
    model.component("comp1").material("mat1").materialType("nonSolid");

    model.component("comp1").physics("cee").feature("init1")
         .set("rho_init", "(p_min + (p_max - p_min) * (x < gap_position))/1[atm]*1.2[kg/m^3]");
    model.component("comp1").physics("cee").feature("init1")
         .set("p_init", "p_min + (p_max - p_min) * (x < gap_position)");

    model.component("comp1").mesh("mesh1").feature("size").set("custom", "on");
    model.component("comp1").mesh("mesh1").feature("size").set("table", "cfd");
    model.component("comp1").mesh("mesh1").feature("size").set("hmax", 0.001);
    model.component("comp1").mesh("mesh1").feature("size").set("hmin", 0.002);
    model.component("comp1").mesh("mesh1").feature("size").set("hgrad", 1.15);
    model.component("comp1").mesh("mesh1").run();
    model.component("comp1").mesh("mesh12").label("Mesh 2");
    model.component("comp1").mesh("mesh12").feature("size").set("hauto", 1);
    model.component("comp1").mesh("mesh12").feature("size").set("custom", "on");
    model.component("comp1").mesh("mesh12").feature("size").set("table", "cfd");
    model.component("comp1").mesh("mesh12").feature("size").set("hmax", 0.001);
    model.component("comp1").mesh("mesh12").feature("size").set("hgrad", 1.05);
    model.component("comp1").mesh("mesh12").run();
    model.component("comp1").mesh("mesh23").label("Mesh 3");
    model.component("comp1").mesh("mesh23").feature("size").set("custom", "on");
    model.component("comp1").mesh("mesh23").feature("size").set("table", "cfd");
    model.component("comp1").mesh("mesh23").feature("size").set("hmax", 0.0025);
    model.component("comp1").mesh("mesh23").feature("size").set("hmin", 0.002);
    model.component("comp1").mesh("mesh23").feature("size").set("hgrad", 1.15);
    model.component("comp1").mesh("mesh23").run();

    model.study().create("std1");
    model.study("std1").create("time", "Transient");
    model.study().create("std2");
    model.study("std2").create("param", "Parametric");
    model.study("std2").create("time", "Transient");
    model.study().create("std3");
    model.study("std3").create("time", "Transient");
    model.study().create("std4");
    model.study("std4").create("time", "Transient");
    model.study().create("std5");
    model.study("std5").create("time", "Transient");
    model.study("std5").feature("time").set("useadvanceddisable", true);

    model.sol().create("sol1");
    model.sol("sol1").attach("std1");
    model.sol().create("sol2");
    model.sol("sol2").attach("std2");
    model.sol().create("sol3");
    model.sol("sol3").study("std2");
    model.sol("sol3").label("Parametric Solutions 1");
    model.sol().create("sol11");
    model.sol("sol11").attach("std3");
    model.sol("sol11").create("st1", "StudyStep");
    model.sol("sol11").create("v1", "Variables");
    model.sol("sol11").create("t1", "Time");
    model.sol("sol11").feature("t1").create("fc1", "FullyCoupled");
    model.sol("sol11").feature("t1").create("ta1", "TimeAdaption");
    model.sol("sol11").feature("t1").feature().remove("fcDef");
    model.sol().create("sol12");
    model.sol("sol12").study("std3");
    model.sol().create("sol13");
    model.sol("sol13").attach("std5");
    model.sol().create("sol14");
    model.sol("sol14").attach("std4");
    model.sol("sol14").create("st1", "StudyStep");
    model.sol("sol14").create("v1", "Variables");
    model.sol("sol14").create("t1", "Time");
    model.sol("sol14").feature("t1").create("fc1", "FullyCoupled");
    model.sol("sol14").feature("t1").feature().remove("fcDef");

    model.result().create("pg1", "PlotGroup1D");
    model.result().create("pg2", "PlotGroup1D");
    model.result().create("pg3", "PlotGroup1D");
    model.result().create("pg4", "PlotGroup1D");
    model.result().create("pg5", "PlotGroup1D");
    model.result().create("pg6", "PlotGroup1D");
    model.result().create("pg7", "PlotGroup1D");
    model.result().create("pg8", "PlotGroup1D");
    model.result().create("pg9", "PlotGroup1D");
    model.result().create("pg10", "PlotGroup1D");
    model.result().create("pg11", "PlotGroup1D");
    model.result().create("pg12", "PlotGroup1D");
    model.result().create("pg13", "PlotGroup1D");
    model.result().create("pg14", "PlotGroup1D");
    model.result().create("pg15", "PlotGroup1D");
    model.result("pg1").create("lngr1", "LineGraph");
    model.result("pg1").feature("lngr1").selection().set(1);
    model.result("pg2").create("lngr1", "LineGraph");
    model.result("pg2").feature("lngr1").selection().set(1);
    model.result("pg2").feature("lngr1").set("expr", "cee.ux");
    model.result("pg3").create("lngr1", "LineGraph");
    model.result("pg3").feature("lngr1").selection().set(1);
    model.result("pg3").feature("lngr1").set("expr", "cee.Ma");
    model.result("pg4").set("data", "dset3");
    model.result("pg4").create("lngr1", "LineGraph");
    model.result("pg4").feature("lngr1").selection().set(1);
    model.result("pg5").set("data", "dset3");
    model.result("pg5").create("lngr1", "LineGraph");
    model.result("pg5").feature("lngr1").selection().set(1);
    model.result("pg5").feature("lngr1").set("expr", "cee.ux");
    model.result("pg6").set("data", "dset3");
    model.result("pg6").create("lngr1", "LineGraph");
    model.result("pg6").feature("lngr1").selection().set(1);
    model.result("pg6").feature("lngr1").set("expr", "cee.Ma");
    model.result("pg7").set("data", "dset5");
    model.result("pg7").create("lngr1", "LineGraph");
    model.result("pg7").feature("lngr1").selection().set(1);
    model.result("pg8").set("data", "dset5");
    model.result("pg8").create("lngr1", "LineGraph");
    model.result("pg8").feature("lngr1").selection().set(1);
    model.result("pg8").feature("lngr1").set("expr", "cee.ux");
    model.result("pg9").set("data", "dset5");
    model.result("pg9").create("lngr1", "LineGraph");
    model.result("pg9").feature("lngr1").selection().set(1);
    model.result("pg9").feature("lngr1").set("expr", "cee.Ma");
    model.result("pg10").set("data", "dset6");
    model.result("pg10").create("lngr1", "LineGraph");
    model.result("pg10").feature("lngr1").selection().set(1);
    model.result("pg11").set("data", "dset6");
    model.result("pg11").create("lngr1", "LineGraph");
    model.result("pg11").feature("lngr1").selection().set(1);
    model.result("pg11").feature("lngr1").set("expr", "cee.ux");
    model.result("pg12").set("data", "dset6");
    model.result("pg12").create("lngr1", "LineGraph");
    model.result("pg12").feature("lngr1").selection().set(1);
    model.result("pg12").feature("lngr1").set("expr", "cee.Ma");
    model.result("pg13").set("data", "dset7");
    model.result("pg13").create("lngr1", "LineGraph");
    model.result("pg13").feature("lngr1").selection().set(1);
    model.result("pg14").set("data", "dset7");
    model.result("pg14").create("lngr1", "LineGraph");
    model.result("pg14").feature("lngr1").selection().set(1);
    model.result("pg14").feature("lngr1").set("expr", "cee.ux");
    model.result("pg15").set("data", "dset7");
    model.result("pg15").create("lngr1", "LineGraph");
    model.result("pg15").feature("lngr1").selection().set(1);
    model.result("pg15").feature("lngr1").set("expr", "cee.Ma");
    model.result().export().create("data1", "Data");

    model.study("std1").feature("time").set("tunit", "ms");
    model.study("std1").feature("time").set("tlist", "range(0, end_time/10, end_time)");
    model.study("std1").feature("time").set("mesh", new String[]{"geom1", "mesh1"});
    model.study("std2").feature("param").set("pname", new String[]{"p_max"});
    model.study("std2").feature("param").set("plistarr", new String[]{"{2, 3, 4, 5, 6}"});
    model.study("std2").feature("param").set("punit", new String[]{"atm"});
    model.study("std2").feature("time").set("tunit", "ms");
    model.study("std2").feature("time").set("tlist", "range(0, end_time/10, end_time)");
    model.study("std2").feature("time").set("mesh", new String[]{"geom1", "mesh1"});
    model.study("std3").feature("time").set("tunit", "ms");
    model.study("std3").feature("time").set("tlist", "range(0, end_time/10, end_time)");
    model.study("std3").feature("time").set("mesh", new String[]{"geom1", "mesh12"});
    model.study("std4").feature("time").set("tunit", "ms");
    model.study("std4").feature("time").set("tlist", "range(0, end_time/10, end_time)");
    model.study("std5").feature("time").set("tunit", "ms");
    model.study("std5").feature("time").set("tlist", "range(0, end_time/10, end_time)");
    model.study("std2").createAutoSequences("jobs");

    model.batch("p1").feature("so1").set("psol", "sol3");

    model.sol("sol1").createAutoSequence("std1");

    model.study("std1").runNoGen();

    model.sol("sol2").createAutoSequence("std2");

    model.study("std2").runNoGen();

    model.sol("sol11").feature("st1").label("Compile Equations: Time Dependent");
    model.sol("sol11").feature("v1").label("Dependent Variables 1.1");
    model.sol("sol11").feature("v1")
         .set("clist", new String[]{"{range(0[ms], end_time/10, end_time)}", "0.001[ms]"});
    model.sol("sol11").feature("t1").label("Time-Dependent Solver 1.1");
    model.sol("sol11").feature("t1").set("tunit", "ms");
    model.sol("sol11").feature("t1").set("tlist", "range(0, end_time/10, end_time)");
    model.sol("sol11").feature("t1").set("odesolvertype", "explicit");
    model.sol("sol11").feature("t1").set("timemethodexp", "erk");
    model.sol("sol11").feature("t1").set("erkorder", 3);
    model.sol("sol11").feature("t1").set("tstepping", "elemexprs");
    model.sol("sol11").feature("t1").set("updtstep", "manual");
    model.sol("sol11").feature("t1").set("ntimestepsupdate", 1);
    model.sol("sol11").feature("t1").set("reacf", false);
    model.sol("sol11").feature("t1").feature("dDef").label("Direct 1");
    model.sol("sol11").feature("t1").feature("aDef").label("Advanced 1");
    model.sol("sol11").feature("t1").feature("fc1").label("Fully Coupled 1.1");
    model.sol("sol11").feature("t1").feature("ta1").label("Adaptive Mesh Refinement 1.1");
    model.sol("sol11").feature("t1").feature("ta1").set("control", "user");
    model.sol("sol11").feature("t1").feature("ta1").set("tfracactive", true);
    model.sol("sol11").feature("t1").feature("ta1").set("tadapsol", "sol12");
    model.sol("sol11").feature("t1").feature("ta1")
         .set("tadapmesh", new String[]{"mesh13", "mesh14", "mesh15", "mesh16", "mesh17", "mesh18", "mesh19", "mesh20", "mesh21", "mesh22"});
    model.sol("sol12").label("Refined Mesh Solution 1");

    model.study("std3").runNoGen();

    model.sol("sol13").createAutoSequence("std5");

    model.study("std5").runNoGen();

    model.sol("sol14").feature("st1").label("Compile Equations: Time Dependent");
    model.sol("sol14").feature("v1").label("Dependent Variables 1.1");
    model.sol("sol14").feature("v1")
         .set("clist", new String[]{"{range(0[ms], end_time/10, end_time)}", "0.001[ms]"});
    model.sol("sol14").feature("t1").label("Time-Dependent Solver 1.1");
    model.sol("sol14").feature("t1").set("tunit", "ms");
    model.sol("sol14").feature("t1").set("tlist", "range(0, end_time/10, end_time)");
    model.sol("sol14").feature("t1").set("odesolvertype", "explicit");
    model.sol("sol14").feature("t1").set("reacf", false);
    model.sol("sol14").feature("t1").feature("dDef").label("Direct 1");
    model.sol("sol14").feature("t1").feature("aDef").label("Advanced 1");
    model.sol("sol14").feature("t1").feature("fc1").label("Fully Coupled 1.1");

    model.study("std4").runNoGen();

    model.result("pg1").label("Density (cee)");
    model.result("pg1").set("xlabel", "Arc length (m)");
    model.result("pg1").set("ylabel", "Density (kg/m<sup>3</sup>)");
    model.result("pg1").set("smooth", "internal");
    model.result("pg1").set("xlabelactive", false);
    model.result("pg1").set("ylabelactive", false);
    model.result("pg1").feature("lngr1").label("Density");
    model.result("pg1").feature("lngr1").set("resolution", "normal");
    model.result("pg2").label("Velocity (cee)");
    model.result("pg2").set("xlabel", "Arc length (m)");
    model.result("pg2").set("ylabel", "Velocity, x-component (m/s)");
    model.result("pg2").set("smooth", "internal");
    model.result("pg2").set("xlabelactive", false);
    model.result("pg2").set("ylabelactive", false);
    model.result("pg2").feature("lngr1").label("Velocity");
    model.result("pg2").feature("lngr1").set("resolution", "normal");
    model.result("pg3").label("Mach Number (cee)");
    model.result("pg3").set("xlabel", "Arc length (m)");
    model.result("pg3").set("ylabel", "Mach number (1)");
    model.result("pg3").set("smooth", "internal");
    model.result("pg3").set("xlabelactive", false);
    model.result("pg3").set("ylabelactive", false);
    model.result("pg3").feature("lngr1").label("Mach Number");
    model.result("pg3").feature("lngr1").set("resolution", "normal");
    model.result("pg4").label("Density (cee) 1");
    model.result("pg4").set("looplevelinput", new String[]{"manual", "all"});
    model.result("pg4").set("looplevel", new String[]{"10", "1, 2, 3, 4, 5"});
    model.result("pg4").set("xlabel", "Arc length (m)");
    model.result("pg4").set("ylabel", "Density (kg/m<sup>3</sup>)");
    model.result("pg4").set("smooth", "internal");
    model.result("pg4").set("xlabelactive", false);
    model.result("pg4").set("ylabelactive", false);
    model.result("pg4").feature("lngr1").label("Density");
    model.result("pg4").feature("lngr1").set("resolution", "normal");
    model.result("pg5").label("Velocity (cee) 1");
    model.result("pg5").set("smooth", "internal");
    model.result("pg5").feature("lngr1").label("Velocity");
    model.result("pg5").feature("lngr1").set("resolution", "normal");
    model.result("pg6").label("Mach Number (cee) 1");
    model.result("pg6").set("smooth", "internal");
    model.result("pg6").feature("lngr1").label("Mach Number");
    model.result("pg6").feature("lngr1").set("resolution", "normal");
    model.result("pg7").label("Density (cee) 2");
    model.result("pg7").set("xlabel", "Arc length (m)");
    model.result("pg7").set("ylabel", "Density (kg/m<sup>3</sup>)");
    model.result("pg7").set("smooth", "internal");
    model.result("pg7").set("xlabelactive", false);
    model.result("pg7").set("ylabelactive", false);
    model.result("pg7").feature("lngr1").label("Density");
    model.result("pg7").feature("lngr1").set("resolution", "normal");
    model.result("pg8").label("Velocity (cee) 2");
    model.result("pg8").set("smooth", "internal");
    model.result("pg8").feature("lngr1").label("Velocity");
    model.result("pg8").feature("lngr1").set("resolution", "normal");
    model.result("pg9").label("Mach Number (cee) 2");
    model.result("pg9").set("smooth", "internal");
    model.result("pg9").feature("lngr1").label("Mach Number");
    model.result("pg9").feature("lngr1").set("resolution", "normal");
    model.result("pg10").label("Density (cee) 3");
    model.result("pg10").set("xlabel", "Arc length (m)");
    model.result("pg10").set("ylabel", "Density (kg/m<sup>3</sup>)");
    model.result("pg10").set("smooth", "internal");
    model.result("pg10").set("xlabelactive", false);
    model.result("pg10").set("ylabelactive", false);
    model.result("pg10").feature("lngr1").label("Density");
    model.result("pg10").feature("lngr1").set("resolution", "normal");
    model.result("pg11").label("Velocity (cee) 3");
    model.result("pg11").set("smooth", "internal");
    model.result("pg11").feature("lngr1").label("Velocity");
    model.result("pg11").feature("lngr1").set("resolution", "normal");
    model.result("pg12").label("Mach Number (cee) 3");
    model.result("pg12").set("smooth", "internal");
    model.result("pg12").feature("lngr1").label("Mach Number");
    model.result("pg12").feature("lngr1").set("resolution", "normal");
    model.result("pg13").label("Density (cee) 4");
    model.result("pg13").set("xlabel", "Arc length (m)");
    model.result("pg13").set("ylabel", "Density (kg/m<sup>3</sup>)");
    model.result("pg13").set("smooth", "internal");
    model.result("pg13").set("xlabelactive", false);
    model.result("pg13").set("ylabelactive", false);
    model.result("pg13").feature("lngr1").label("Density");
    model.result("pg13").feature("lngr1").set("resolution", "normal");
    model.result("pg14").label("Velocity (cee) 4");
    model.result("pg14").set("smooth", "internal");
    model.result("pg14").feature("lngr1").label("Velocity");
    model.result("pg14").feature("lngr1").set("resolution", "normal");
    model.result("pg15").label("Mach Number (cee) 4");
    model.result("pg15").set("smooth", "internal");
    model.result("pg15").feature("lngr1").label("Mach Number");
    model.result("pg15").feature("lngr1").set("resolution", "normal");
    model.result().export("data1").set("data", "dset3");
    model.result().export("data1").set("looplevelinput", new String[]{"manual", "all"});
    model.result().export("data1").set("looplevel", new String[]{"10", "1, 2, 3, 4, 5"});
    model.result().export("data1").set("expr", new String[]{"rho", "cee.p", "cee.U", "cee.Ma"});
    model.result().export("data1").set("unit", new String[]{"kg/m^3", "Pa", "m/s", "1"});
    model.result().export("data1")
         .set("descr", new String[]{"Density", "Absolute pressure", "Velocity magnitude", "Mach number"});
    model.result().export("data1").set("exporttype", "vtu");
    model.result().export("data1")
         .set("filename", "C:\\0. Users\\YandexDisk\\\u041a\u043e\u043c\u043f\u044c\u044e\u0442\u0435\u0440 DESKTOP-6OBKD3F\\Work\\\u0424\u0438\u0437\u0442\u0435\u0445\\3. \u041a\u0430\u0444\u0435\u0434\u0440\u0430\\\u041a\u0443\u0440\u0441 \u041f\u0440\u0438\u043c\u0435\u043d\u0435\u043d\u0438\u0435 \u0440\u0430\u0441\u0447\u0435\u0442\u043d\u044b\u0445 \u043f\u0430\u043a\u0435\u0442\u043e\u0432 \u0434\u043b\u044f \u0440\u0435\u0448\u0435\u043d\u0438\u044f \u043a\u043e\u043c\u043f\u043b\u0435\u043a\u0441\u043d\u044b\u0445 \u0444\u0438\u0437\u0438\u0447\u0435\u0441\u043a\u0438\u0445 \u0437\u0430\u0434\u0430\u0447\\\u041c\u0430\u0442\u0435\u0440\u0438\u0430\u043b\u044b \u043a\u0443\u0440\u0441\u0430\\\u041c\u043e\u0434\u0435\u043b\u0438 \u0434\u043b\u044f \u043a\u0443\u0440\u0441\u0430\\\u0417\u0430\u0434\u0430\u0447\u0430 1\\Task1_SV_data_09ms.vtu");

    return model;
  }

  public static void main(String[] args) {
    run();
  }

}
