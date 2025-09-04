package prg;

import java.awt.*;
/*
git rm -r --cached Configs/
git rm -r --cached *.txt

 */


//Главный модуль запуска
public  class MES {

    public MES() {
    }

    public static void main(String[] args) {
        if (args.length>0) {
            V.CONFIGS_DIRECTORY=args[0]; //ДИРЕКТОРИЯ
            FF.Dir_Create(V.CONFIGS_DIRECTORY);  //создание дирктории
            System.out.println(V.CONFIGS_DIRECTORY);
        }
        if (args.length>1) {
            V.USER_NAME=args[1];  // ПАРОЛЬ
        }
        //ДОПОЛНИТЕЛЬНЫЕ ФУНКЦИИ ДОСТУПА
        V.USER_MENUD.add(new String[]{"101", "Импорт списка заказов на дату запуска "});
        V.USER_MENUD.add(new String[]{"102", "Управление статусами заданий "});

        V.T_USERS = "users"; // пользователи доступ
        V.T_HISTORY_SESSION = "history_session"; // сесии входа
        V.T_HISTORY = "history"; // история запросов корректуры
        V.V_BASIC_TABLE = "basic_table"; // список таблиц в базе
        V.V_BASIC_COLUMN = "basic_column"; // список таблиц в базе
        System.setProperty("file.encoding", "UTF-8");
        // ПОЛЯ ПЕРЕВОДИМЫЕ В BOOLEAN
        V.BOOLEAN_POLES=new String[]{"s_query.author","s_query.log"};  //

        //**********************************************
        V.ARM=8;  //
        V.TITLE = "Сервис для MES-Планировщик ";
        V.VER = 1.39;
        V.NVER= V.TITLE + FF.STR(V.VER)+ " от 02.09.2025г.";
        V.VER_INFO=" Разработчик ООО 'Лацит'\n   ";
        V.PROGRAMM = "SERVICES";
        V.VER_CHANGE="";
        V.VER_CHANGE = V.VER_CHANGE + "1.0 -Запуск проекта"+ "\n";
        V.VER_CHANGE = V.VER_CHANGE + "1.0 -Меню "+ "\n";
        EventQueue.invokeLater(new Runnable() {  //для безопастности запуска swing
            public void run() {
                Start PRG = new Start(this.getClass()); //после запуска создается объект V._SCREEN
                if (!PRG.input()) {
                    P.SYSTEM_EXIT();// закрытие приложения
                }
                PRG.updatePRG();// проверка обновлений на локальной базе

/*
                V.USER_MENU="###";
                V.USER_ADMIN=3;
*/
//                VMES.RESTORE_FILE_MES(); //восстановление настроек приложение
                Var_Apl.RESTORE_FILE_APL(0); //восстановление настроек приложение
                V.Main_Menu=new Menu_s(); // показ меню
                Open.RUN(); //ОПРЕДЕЛЕНИЕ КОНФИГУРАЦИИ
                V._SCREEN.setTitle(V.TITLE + "        Пользователь:" + V.USER_FIO+" "+V.NVER+"     "+V.Conn[0].CONNECT_URL);
                if (!FF.EMPTY(V.DO_FORM)) {
                    P.DOFORM(V.DO_FORM);
                }
                //   menu.SetVisible(false);
                //   V.TOOLBAR.setVisible(false);

            }
        });  // ЗАПУСК МОДУЛЕЙ ФРАЙМВОРКА

    }
    public static boolean run_start() {
        //VMES.RESTORE_FILE_MES(); ; //ОБЩИЕ НАСТРОЙКИ
        Open.CONFIG();
/*
        V.MENU_ITEMS1.clear();
        V.MENU_ITEMS2.clear();
        V._SCREEN.remove(V._SCREEN.getMenuBar());
        VMES._MENU=null;
        VMES._MENU = new Menu_s();
*/
        V._SCREEN.setTitle(V.TITLE + "        Пользователь:" + V.USER_FIO+" Конфигурация:"+A.GETVALS("CONFIG.ID")+" "+V.CONNECT_URL);
        V._SCREEN.LOC_ABOUT();
        if (!"".equals(VMES.DO_FORM.trim())) { //ЕСЛИ НЕ ПУСТОЕ ТО ЗАПУСК ФОРМЫ
            P.DOFORM(VMES.DO_FORM.trim());
        }

        return true ;
    }


}
/*
 */