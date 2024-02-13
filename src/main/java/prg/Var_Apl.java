package prg;

import elements.Formr;
import elements.Gridr;
import elements.Reportr;
import elements.Treer;
import oracle.jdbc.OracleTypes;
import org.json.JSONObject;

import java.sql.CallableStatement;
import java.sql.SQLException;
import java.util.Objects;

public class Var_Apl {
    public static String idConfig = "1"; //ИДЕНТИЦИКАТОР ТЕКУЩЕЙ НАСТРОЙКИ
    public static String idStation = "0"; //ИДЕНТИЦИКАТОР ТЕКУЩЕЙ станции
    public static String idPRINT = "0"; //ИДЕНТИЦИКАТОР  ПРИНТСЕРВЕРА АВТОПЕЧАТИ ЭТИКЕТОК МАТЕРИАЛОВ
    public static String textPRINT = ""; //ОПИСАНИЕ  ПРИНТСЕРВЕРА АВТОПЕЧАТИ ЭТИКЕТОК МАТЕРИАЛОВ
    public static String idDEVICE = "0"; //ИДЕНТИЦИКАТОР  МАШИНЫ КОНТРОЛЯ КАЧЕСТВА СУРОВОГО
    public static String textDEVICE = ""; //ОПИСАНИЕ  МАШИНЫ КОНТРОЛЯ КАЧЕСТВА СУРОВОГО

    public static String Config_APL = V.CONFIGS_DIRECTORY + "Config_APL.mem"; //  ВЫЗОВ ФОРМЫ ПРИ ЗАПУСКЕ
    public static String[] PRINT_LABEL1 = {"Принтер Маркировка рулонов материалов ", "Принтер Штрихкода дефектовки", "Принтер Печать прочих этикеток"};  //настройка печати этикеток НАЗВАНИЕ ПЕЧАТИ
    public static String[] PRINT_LABEL2 = {"", "", ""};  //настройка печати этикеток ИМЕНА ПРИНТЕРА ДЛЯ ТЕРМОТРАНСФЕРНОЙ ПЕЧАТИ
    public static String[] COM_1 = {"Порт для <Ручной сканер.Комплектация кроя>","Порт для сканера <Контролер полотна>","Порт для датчика веса <Контролер полотна>"};  //настройка СОМ портов назначение
    public static String[] COM_2 = {"", "",""};  //         //настройка СОМ портов имя
    public static String[] IP_1 = {"Адресс для датчика веса <Контролер полотна>"};  //настройка IP и портов имя
    public static String[] IP_2 = {"0.0.0.0"};  //         ////настройка IP и портов ip адрес
    public static String[] IP_3 = {"0"};  //         ////настройка IP и портов номер порта

    public static String[] STATUS_DOC_MATERIAL = {"ПРОВЕДЕН", "ПОМЕЧЕН НА УДАЛЕНИЕ", "ОТПРАВЛЕН НА ПРИЕМ", "ФОРМИРУЕТСЯ"};  //виды статусов документов
    public static String[] STATUS_ZAK_MATERIAL = {"ВЫПОЛНЕНА", "ПОМЕЧЕНА НА УДАЛЕНИЕ", "ОТПРАВЛЕНА ПОСТАВЩИКУ", "ФОРМИРУЕТСЯ", "ПОДТВЕРЖДЕНА", "ОТГРУЗКА", "ДОУМПЛЕКТАЦИЯ"};  //виды статусов заявок
    public static String[] STATUS_PLAN_PROIZV = {"ЗАКРЫТ", "ПОМЕЧЕН НА УДАЛЕНИЕ", "В РАБОТЕ", "ФОРМИРУЕТСЯ", "ЗАКАЗАНО", "В ПУТИ", "В РАЗРАБОТКЕ", "НАЗН. ОСТАТКОВ", "БРЕНДЫ", "СКОМПЛЕКТОВАН"};  //виды статусов планов
    public static String[] ISORDER_PLAN_PROIZV = {"собственное РБ", "заказ готовой", "давальческое Узбекистан", "собственное Узбекистан"};  //виды заказов планов

    public static String FILE_LABEL2 = V.CONFIGS_DIRECTORY + "Print_Label.mem"; //ФАЙЛ НАСТРОЙКИ ПРИНТЕРОВ ДЛЯ ЭТИКЕТОК
    public static String FILE_COM2 = V.CONFIGS_DIRECTORY + "COM.mem"; //ФАЙЛ НАСТРОЙКИ ПРИНТЕРОВ ДЛЯ ЭТИКЕТОК
    public static String FILE_IP2 = V.CONFIGS_DIRECTORY + "IP.mem"; //ФАЙЛ НАСТРОЙКИ IP АДРЕСОВ
    public static String FILE_PORT2 = V.CONFIGS_DIRECTORY + "PORT.mem"; //ФАЙЛ НАСТРОЙКИ ПООРТОВ АЛРЕСОВ


    /**
     * НАСТРОЙКИ  В ФАЙЛ  ГЛОБАЛЬНЫЕ ПЕРЕМЕННЫЕ
     */
    public static void SAVE_FILE_APL(int nfile) {
        if (nfile == 0 || nfile == 1) {
            P.SAVETOMEM(Config_APL, new String[]{idConfig, idPRINT, textPRINT, idDEVICE, textDEVICE});
        }
        if (nfile == 0 || nfile == 2) {
            P.SAVETOMEM(Var_Apl.FILE_LABEL2, Var_Apl.PRINT_LABEL2); //ПРИНТЕРА ЭТИКЕТОК
        }
        if (nfile == 0 || nfile == 3) {
            P.SAVETOMEM(FILE_COM2, Var_Apl.COM_2); //COM ПОРТЫ
        }
        if (nfile == 0 || nfile == 4) {
            P.SAVETOMEM(FILE_IP2, Var_Apl.IP_2); //IP
        }
        if (nfile == 0 || nfile == 5) {
            P.SAVETOMEM(FILE_PORT2, Var_Apl.IP_3); //ПОРТЫ
        }


    }

    /**
     * НАСТРОЙКИ  ИЗ ФАЙЛА В ГЛОБАЛЬНЫЕ ПЕРЕМЕННЫЕ
     */
    public static void RESTORE_FILE_APL(int nfile) {
        if (nfile == 0 || nfile == 1) {
            if (!FF.FILE(Config_APL)) {  //НАСТРОЙКА ПЕРЕМЕННЫХ
                SAVE_FILE_APL(1);
            }
            String[] anew = P.RESTOREMEM(Config_APL, 5);
            assert anew != null;   //если NULL то выбросит из дальнейшей обработки
            idConfig = anew[0].equals("") ? "1" : anew[0];
            idPRINT = anew[1].equals("") ? "0" : anew[1];
            textPRINT = anew[2];
            idDEVICE = anew[3].equals("") ? "0" : anew[3];
            textDEVICE = anew[4];

            //  if (anew.length>2 )   {        V.FONT_MENU=FF.VAL(anew[2]);}
        }
        if (nfile == 0 || nfile == 2) {
            if (!FF.FILE(FILE_LABEL2)) {  //НАСТРОЙКА ПЕЧАТИ ЭТИКЕТОК
                SAVE_FILE_APL(2);
            }
            //VS.PRINT_LABEL2
            String[] anew = P.RESTOREMEM(FILE_LABEL2, 2);
            for (int i = 0; i < PRINT_LABEL2.length && i < Objects.requireNonNull(anew).length; i++) {
                PRINT_LABEL2[i] = anew[i];
            }
        }
        if (nfile == 0 || nfile == 3) {
            if (!FF.FILE(FILE_COM2)) {  //НАСТРОЙКА COM ПОРТОВ
                SAVE_FILE_APL(3);
            }
            String[] anew = P.RESTOREMEM(FILE_COM2, 2);
            for (int i = 0; i < COM_2.length && i < Objects.requireNonNull(anew).length; i++) {
                COM_2[i] = anew[i];
            }
        }
        if (nfile == 0 || nfile == 4) {
            if (!FF.FILE(FILE_IP2)) {  //НАСТРОЙКА IP
                SAVE_FILE_APL(4);
            }
            String[] anew = P.RESTOREMEM(FILE_IP2, 2);
            for (int i = 0; i < IP_2.length && i < Objects.requireNonNull(anew).length; i++) {
                IP_2[i] = anew[i];
            }
        }
        if (nfile == 0 || nfile == 5) {
            if (!FF.FILE(FILE_PORT2)) {  //НАСТРОЙКА IP
                SAVE_FILE_APL(5);
            }
            String[] anew = P.RESTOREMEM(FILE_PORT2, 2);
            for (int i = 0; i < IP_3.length && i < Objects.requireNonNull(anew).length; i++) {
                IP_3[i] = anew[i];
            }
        }


    }

    /**
     * Вызов формы справочника для выбора значения
     *
     * @param form     - объкт формы источника вызова
     * @param name     - имя поля
     * @param formFrom - имя вызываемой формы
     * @param pole     - имя аоля импорта значения
     */
    public static Object DBLCLICK_ALL(Formr form, String name, String formFrom, String pole) {
        form.VALIDON = false;
        Formr f = P.DOFORM(formFrom, 1);
        form.VALIDON = true;
        if (V.PARAMOT == null) {
            return null;
        }
        if (name != null) {
            form.GETF(name).SETVALUE(A.GETVAL(pole));
        }
        return A.GETVAL(pole);
    }

    /**
     * Валидация введенного значения с заполнением найденных данных
     *
     * @param form  - текущая форма
     * @param sele  - запрос проверки
     * @param param - поля для заполнения
     * @param out   - поля источники заполнения
     * @return - false при ошибке выполнения
     */
    public static boolean VALID_ALL(Formr form, String sele, String[] param, String[] out) {
        String AL = "UD_V";
        if (!form.VALIDON) {
            return true;
        }
        P.SQLEXECT(sele, AL);
        if (A.RECCOUNT(AL) == 0) {
            P.MESSERR("Значение не найдено !");
            return false;
        }
        if (A.RECCOUNT(AL) > 1) {
            int n = P.MENU(P.FILL_ARRAY_FROM_ALIAS(AL), null);
            if (n == 0) {
                return false;
            }
            A.GOTO(AL, n);
        }

        for (int i = 0; i < param.length; i++) {
            if (form.GET(param[i], form.F) != -1) {
                form.GETF(param[i]).SETVALUE(A.GETVAL("UD_V." + out[i]));
            }
        }
        return true;
    }


    public static String web_out_msg(String out) {
        JSONObject json = null;
        try {
            json = new JSONObject(out); // мой json в виде строки
        } catch (Exception e) {
            P.MESSERR("Внимание!!!! Формат не соответствует формату JSON \n" + out);
            //не json
            return null;
        }
        String str = "";
        if (json.optInt("status", 1) == 1) { //ошибка
            str = str + "    ОШИБКА" + "\n";
            str = str + json.optString("error", "Ошибка сообщения error") + "\n";
        } else {
            str = str + "    ВЫПОЛНЕНО" + "\n";
        }
        str = str + json.optString("mess", "Ошибка сообщения mess") + "\n";
        str = str + json.optString("data", "Ошибка сообщения data") + "\n";

        return str;
    }

    /**
     * Общий метод выполнения функциональных кнопок на формах с деревом
     *
     * @param form     - форма
     * @param name     - имя кнопки
     * @param TR       - дерево
     * @param grid     - грид
     * @param AL_TREE- алиас дерева
     * @param AL1      - алиас грида
     * @param TABLE    - таблица обновления "Gpartner..s_material"
     * @param KEY      - ключ  формирования уникального идентификатора "material"
     */
    public static void CLICK_ALL_TREE(Formr form, String name, Treer TR, Gridr grid, String AL_TREE, String AL1, String TABLE, String KEY) {//нажатие мышки на объекты формы
        if ("CH0".equals(name)) {//Включить
            form.QUERY(grid);
            grid.SETFOCUS();
        }

        if ("TREE".equals(name)) {
            form.STR1 = A.GETVALS(AL_TREE + ".NAIM");
            form.STR2 = A.GETVALS(AL_TREE + ".ITEM_ID");
            form.QUERY(grid);
            grid.SETFOCUS();
            //   P.MESS(form.STR1+"\n"+form.STR2);
        }
        if ("B32".equals(name)) {//Для кнопки B32 при вызове как справочник для выбора значений
//            V.PARAMOT = new String[]{"OK"};
            V.PARAMOT = new String[]{form.STR2};
            form.DESTROY();
        }


        if ("Tree_".equals(FF.SUBSTR(name, 1, 5))) {//кновки для корректуры дерева для дерева
            if (form.STR2.equals("0") && !"Tree_INS".equals(name)) {
                P.MESSERR("Выберите группу в дереве для операции");
                return;
            }
            if ("Tree_INS".equals(name)) {//ДЛЯ ВСТАВКИ
                P.DOCORRECT("Введите данные:", new Object[]{"Название группы:", V.TYPE_CHAR, "", "Tree_UPD".equals(name) ? form.STR1 : ""});
                if (V.PARAMOT == null || V.PARAMOT[0].equals("F")) {
                    return;
                }
                ;
                String AL = "UD";
                V.SELE = "EXEC Gpartner..punictabl '" + KEY + "',1,null,99999999";
                if (P.SQLEXECT(V.SELE, AL) == null) {
                    return;
                }
                ;
                V.SELE = "INSERT INTO " + TABLE + " (NAIM,DATEVRKV,USERVRKV,ITEM_ID,PARENT_ID,ISFOLDER,CODE_TYPE,KLIENT_ID) ";
                V.SELE = V.SELE + " VALUES('" + V.PARAMOT[1] + "',dbo.sys_now(),'" + V.USER_FIO + "'," + A.GETVALSQL(AL + ".NOMER") + "," + form.STR2 + ",1,7,0)";
                if (P.SQLEXECUT(V.SELE) != true) {
                    return;
                }
                TR.QUERY(); //ПЕРЕГРУЗКА ДЕРЕВА
                int rec = A.LOCATE(AL_TREE + ".ITEM_ID", A.GETVAL(AL + ".NOMER"));
                int nomer = A.GETVALN(AL_TREE + ".NOMER");
                TR.GORECNO(nomer);

            }
            if ("Tree_UPD".equals(name)) {//ДЛЯ КОРРЕКТУРЫ
                P.DOCORRECT("Введите данные:", new Object[]{"Название группы:", V.TYPE_CHAR, "", "Tree_UPD".equals(name) ? form.STR1 : ""});
                if (V.PARAMOT == null || V.PARAMOT[0].equals("F")) {
                    return;
                }
                ;
                V.SELE = "UPDATE " + TABLE + " SET NAIM='" + V.PARAMOT[1] + "'  WHERE ITEM_ID=" + form.STR2;
                if (P.SQLEXECUT(V.SELE) != true) {
                    return;
                }
                TR.QUERY(); //ПЕРЕГРУЗКА ДЕРЕВА
                int rec = A.LOCATE(AL_TREE + ".ITEM_ID", A.GETVAL(AL1 + ".ITEM_ID"));
                int nomer = A.GETVALN(AL_TREE + ".NOMER");
                TR.GORECNO(nomer);

            }
            if ("Tree_DEL".equals(name)) {//УДАЛЕНИЕ
                if (form.STR2.equals("1")) {
                    P.MESSERR("Удаление группы " + form.STR1 + " запрещено !!!!");
                    return;
                }
                if (P.MESSYESNO("Удалить все данные по группе " + form.STR1 + " ?") != 0) {
                    return;
                }
                //  V.SELE =          "BEGIN TRANSACTION";
                V.SELE = V.SELE + " EXEC Gpartner..del_tree '" + form.STR2 + "','s_" + KEY + "'";
                //  V.SELE = V.SELE + "COMMIT TRANSACTION";

                if (P.SQLEXECUT(V.SELE) != true) {
                    return;
                }
                TR.QUERY(); //ПЕРЕГРУЗКА ДЕРЕВА
            }
            if ("Tree_LOC".equals(name)) {//ПОИСК ПО ДЕРЕВУ
                P.DOCORRECT("Введите данные", new Object[]{"Часть названия:", V.TYPE_CHAR, "", ""});
                if (V.PARAMOT == null || V.PARAMOT[0].equals("F")) {
                    return;
                }
                ;
                String AL = "UD_" + AL1;
                V.SELE = "";
                V.SELE = V.SELE + "SELECT * FROM " + TABLE + " WHERE ISFOLDER=1 AND UPPER(NAIM) LIKE '%" + V.PARAMOT[1].toUpperCase() + "%'   ORDER BY NAIM   \n";
                P.SQLEXECT(V.SELE, AL);
                boolean tf = P.DOVIEW(AL, "ВЫБЕРИТЕ ДАННЫЕ ", "Ид. ", "Наименование",
                        "ITEM_ID", "NAIM", 60, 450);
                if (!tf) {
                    return;
                }
                String ITEM_ID = A.GETVALS(AL + ".ITEM_ID");
                int rec = A.LOCATE(AL_TREE + ".ITEM_ID", ITEM_ID);
                int nomer = A.GETVALN(AL_TREE + ".NOMER");
                TR.GORECNO(nomer);
                return;

                //TR[0].find("Волокно2-783");
            }
            if ("Tree_REF".equals(name)) {//ОБНОВЛЕНИЕ
                TR.SAVE(); //СОХРАНЯЕМ РАЗВЕРТЫВАНИЕ И ПОЗИЦИЮ ПО  ДЕРЕВУ
                TR.QUERY(); //ПЕРЕГРУЗКА ДЕРЕВА
                TR.RESTORE(); //ВОССТАНАВЛИВАЕМ РАЗВЕРТЫВАНИЕ И ПОЗИЦИЮ ПО ДЕРЕВУ
                return;
            }
            if ("Tree_MOV".equals(name)) {//ПЕРЕМЕСТИТЬ  В ГРУППУ
                if (form.STR2.equals("0")) {
                    P.MESSERR("Выберите группу  для операции");
                    return;
                }
                String PARENT_ID = A.GETVALS(AL1 + ".PARENT_ID");
                P.DOCORRECT("Перемещение группы " + PARENT_ID, new Object[]{"КОД НОВОЙ ГРУППЫ:", V.TYPE_NUMERIC, "9999999", "0"});
                if (V.PARAMOT[1].equals("0")) {
                    P.MESSERR("Ошибка ввода 0");
                    return;
                }
                V.SELE = "";
                V.SELE = V.SELE + "SELECT * FROM " + TABLE + " WHERE ITEM_ID=" + V.PARAMOT[1] + " AND  ISFOLDER=1   \n";
                String AL = "UD";
                if (P.SQLEXECT(V.SELE, AL) == null) {
                    return;
                }
                if (A.RECCOUNT(AL) == 0) {
                    P.MESSERR("Группа  с кодом " + V.PARAMOT[1] + " не найдена");
                    return;
                }
                V.SELE = "UPDATE " + TABLE + " SET PARENT_ID=" + V.PARAMOT[1] + " WHERE PARENT_ID=" + A.GETVALS(AL1 + ".PARENT_ID") + "\n";
                V.SELE = V.SELE + "DELETE FROM " + TABLE + " WHERE ITEM_ID=" + A.GETVALS(AL1 + ".PARENT_ID") + "\n";
                //V.SELE = V.SELE + "UPDATE s_material SET PARENT_ID=" + A.GETVALS("UD.NOMER") + " WHERE ITEM_ID="+A.GETVALS(AL1+".PARENT_ID")+"\n";
                //V.SELE = V.SELE + "UPDATE s_material SET PARENT_ID=" + A.GETVALS("UD.NOMER") + " WHERE PARENT_ID="+A.GETVALS(AL1+".PARENT_ID")+"\n";

                if (P.SQLEXECUT(V.SELE) != true) {
                    return;
                }
                TR.QUERY(); //ПЕРЕГРУЗКА ДЕРЕВА
                //           }

            }

        }

        if ("B2".equals(name)) {//поиск в основной таблице
            P.DOCORRECT("Введите данные", new Object[]{"Часть названия:", V.TYPE_CHAR, "", ""});
            if (V.PARAMOT[1].length() < 4) {
                P.MESSERR("Не менее 4 знаков");
                return;
            }
            String AL = "UD_" + AL1;
            V.SELE = "";
            V.SELE = V.SELE + "SELECT * FROM " + TABLE + " WHERE UPPER(NAIM) LIKE '%" + V.PARAMOT[1].toUpperCase() + "%'  AND  ISFOLDER=0  ORDER BY NAIM   \n";
            P.SQLEXECT(V.SELE, AL);
            boolean tf = P.DOVIEW(AL, "ВЫБЕРИТЕ ДАННЫЕ ", "Идентификатор ", "Наименование", "Ид.группы",
                    "ITEM_ID", "NAIM", "PARENT_ID", 60, 350, 60);
            if (!tf) {
                return;
            }
            int rec = A.LOCATE(AL_TREE + ".ITEM_ID", A.GETVAL(AL + ".PARENT_ID"));
            int nomer = A.GETVALN(AL_TREE + ".NOMER");
            TR.GORECNO(nomer);
            grid.GORECNO(A.LOCATE(AL1 + ".ITEM_ID", A.GETVAL(AL + ".ITEM_ID")));

        }

    }

    //ВЫПОЛНЕНИЕ ХРАНИМОЙ ПРОЦЕДУРЫ overall
    public static String overall(String nameProc, String in) {
        String out = null;
        CallableStatement cstmt = null;
        try {
            cstmt = V.Conn[0].CONN.prepareCall("{call " + nameProc + "(?, ?)}");
            cstmt.setString(1, in); //входной json
            cstmt.registerOutParameter(2, OracleTypes.VARCHAR);

            cstmt.execute();
            out = cstmt.getString(2);  //
        } catch (SQLException e) {
            //e.printStackTrace();
            String err = "  Ошибка выполнения overall " + in + "\n" + e.getMessage();
            System.out.println(Func.DATETIMEMS() + err);
            P.MESSERR(err);
        }
        return out;
    }

    public static double get_weight(int ID) {
        String AL1 = "UD";
        if (P.SQLEXECT("SELECT * FROM r_massaK WHERE ID=" + ID, AL1) == null) {
            return 0;
        }
        String url = A.GETVALS(AL1, "REQ_W");
        String json_out = P.WEB_GET(url, "", "");
        if (json_out.equals("@ERR")) return -1;
        //P.MESS(json_out); ;
        JSONObject jsonObout = null;
        try {
            jsonObout = new JSONObject(json_out);
        } catch (Exception e) {
            //FF._CLIPTEXT(json);
            P.MESS("Ошибка в полученных данных " + (json_out == null ? "NULL" : json_out) + "\n" + e.toString());
            return -1;
        }
        if (jsonObout.getInt("code_error") != 0) {
            //FF._CLIPTEXT(json);
            P.MESS(jsonObout.getString("mess_error"));
            return -1;
        }
        double weight = jsonObout.getDouble("weight");
        //P.MESS(jsonObout.getString("mess_error"));
        return weight;
    }

    /**
     * Печать этикетки на рулон ткани
     * @param scan - штрихкод рулона
     * @param print_name - имя принтера
     * @param id - идентификатор записи
     * @return
     */
    public static int print_scan_mat(String scan, String print_name, int id) {
        V.SELE = "SELECT '<КОЛ-ВО>'+USERKRKV AS VID,BARCODE AS SCAN,A.* FROM Gpartner..label_mat A WHERE A.BARCODE =" + scan;
        Reportr.INIT(V.SELE); //запрос в отчете
        V.TF = Reportr.RUN("mat_10x15", print_name, true); //на термотрансферный принтер без окна выбора
        if (V.TF && id>0) {
            V.SELE = "UPDATE r_print_load SET PC_P='" + V.USER_FIO + "',DATE_P=dbo.sys_now() WHERE ID =" + id;
            if (P.SQLEXECUT(V.SELE) != true) {
                //P.MESSERR("Ошибка фиксации данных печати ...");
                // CLICK_ALL("B0"); // ОТКЛЮЧАЕМ ТАЙМЕР
                return -1;
            }
        }
        return 1;
    }

}