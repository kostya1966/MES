package prg;

import elements.MenuMain;

/**
 * Меню приложения FFM
 */

public class Menu_s extends MenuMain {

    public Menu_s() {
        super(V._SCREEN, new java.awt.Font(V.FONT_MENU_NAME, V.FONT_MENU_STYLE, V.FONT_MENU_SIZE), V.USER_MENU, V.USER_ADMIN);  // В НАСТРОЙКАХ
                    System.out.println("Шрифт меню "+ V.FONT_MENU_NAME+","+ FF.STR(V.FONT_MENU_STYLE)+","+ FF.STR(V.FONT_MENU_SIZE));
        // mbar.requestFocus();
    }


    @Override
    public void DESCR(String key) {
        String par="";

        par="1";
        ADDLIST(par, "НСИ(подготовка)");
        //ADDLIST(par+".1", "Справочник оборудования");//
        //if ((par+".1").equals(key)) {            P.DOFORM("st_eq"); }
        ADDLIST(par+".2", "Справочник тех. операций");//
        if ((par+".2").equals(key)) {            P.DOFORM("st_op"); }
        ADDLIST(par+".3", "Справочник тех. маршрутов");//
        if ((par+".3").equals(key)) {            P.DOFORM("s_drive"); }

        par="2";
        ADDLIST(par, "Данные процессов");
        ADDLIST(par+".1", "Загрузка заданий из ERP системы");//
        if ((par+".1").equals(key)) {            P.DOFORM("st_zakaz_import"); }
        ADDLIST(par+".2", "Список плановых заданий");//
        if ((par+".2").equals(key)) {            P.DOFORM("d_task"); }
        ADDLIST(par+".3", "Список заданий с раскладки (кожзадания)");//
        if ((par+".3").equals(key)) {            P.DOFORM("d_taskp"); }
        ADDLIST(par+".4", "Статус оборудования");//
        if ((par+".4").equals(key)) {            P.DOFORM("e_eq"); }
        ADDLIST(par+".5", "Текущее выполнение заданий по тех. операциям ");//
        if ((par+".5").equals(key)) {            P.DOFORM("e_taskp"); }
        ADDLIST(par+".6", "Протокол обмена сообщениями по выполнению операций");//
        if ((par+".6").equals(key)) {            P.DOFORM("log_taskp"); }
        ADDLIST(par+".7", "Лог статуса задания для оборудования");//
        if ((par+".7").equals(key)) {            P.DOFORM("log_task_id"); }
        ADDLIST(par+".8", "Текущее выполнение заданий (новый вариант) ");//
        if ((par+".8").equals(key)) {            P.DOFORM("e_taskp_full"); }

        par="3";
        ADDLIST(par, "MES(управление)");
        ADDLIST(par+".1", "Пульт управления");//
        if ((par+".1").equals(key)) {            P.DOFORM("DISP"); }
        ADDLIST(par+".3", "Протокол выполнения заданий");//
        if ((par+".3").equals(key)) {            P.DOFORM("log"); }
        ADDLIST(par+".4", "Протокол сообщения об ошибках");//
        if ((par+".4").equals(key)) {            P.DOFORM("err"); }
        ADDLIST(par+".5", "Список выполняемых WEB запросов");//
        if ((par+".5").equals(key)) {            P.DOFORM("s_query"); }
        ADDLIST(par+".6", "Список ролей авторизации");//
        if ((par+".6").equals(key)) {            P.DOFORM("s_author_roles"); }
        ADDLIST(par+".7", "Данные по доступу ролей к запросам по авторизации");//
        if ((par+".7").equals(key)) {            P.DOFORM("d_author_query_roles_v"); }

        par="4";
        i=0;
        i++;
        ADDLIST(par, "Сервис-Настройка");
        ADDLIST(par+"."+i, "Настройка конфигурации системы");//
        if ((par+"."+i).equals(key)) {            P.DOFORM("CONFIG"); }
        i++;
        ADDLIST(par+"."+i, "Настройка пользователей",3);//
        if ((par+"."+i).equals(key)) {            P.DOFORM("users");       }
        i++;
        ADDLIST(par+"."+i, "Настройка окружения MES",3);//
        if ((par+"."+i).equals(key)) {            P.DOFORM("Config_MES");       }
        i++;
        ADDLIST(par+"."+i, "Локальные настройки приложения",3);
        if ((par+"."+i).equals(key)) {            P.DOFORM("ConfigLoc"); }
        i++;
        ADDLIST(par+"."+i, "Тест MQTT",3);
        if ((par+"."+i).equals(key)) {            P.DOFORM("MQTT_TEST"); }
        i++;
        ADDLIST(par+"."+i, "Тест KAFKA",3);
        if ((par+"."+i).equals(key)) {            P.DOFORM("KAFKA_TEST"); }
        i++;
        ADDLIST(par+"."+i, "Загрузка обновления для текущего ПО",3);
        if ((par+"."+i).equals(key)) {            P.DOFORM("RI_PROJECT_STORAGE"); }
        i++;
        ADDLIST(par+"."+i, "Планировщик заданий",3);
        if ((par+"."+i).equals(key)) {            P.DOFORM("RI_JOB_METOD"); }
        ADDLIST("9", "Выход ALT-F4",1);
        if ("9".equals(key)) {
            P.SYSTEM_EXIT();
        }
        
    }


}
