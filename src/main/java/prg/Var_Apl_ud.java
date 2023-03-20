package prg;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.lacit.json_class.ClassJson;
import elements.Formr;
import org.json.JSONObject;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Objects;

public class Var_Apl_ud {
    public static String idConfig ="1"; //ИДЕНТИЦИКАТОР ТЕКУЩЕЙ НАСТРОЙКИ
    public static String idStation ="0"; //ИДЕНТИЦИКАТОР ТЕКУЩЕЙ станции
    public static String Config_APL = V.CONFIGS_DIRECTORY+"Config_APL.mem"; //  ВЫЗОВ ФОРМЫ ПРИ ЗАПУСКЕ
    public static String[] PRINT_LABEL1 ={"Этикетки на ячейки хранения","Маркировка  ТМЦ","Печать прочих этикеток"};  //настройка печати этикеток НАЗВАНИЕ ПЕЧАТИ
    public static String[] PRINT_LABEL2 ={"","",""};  //настройка печати этикеток ИМЕНА ПРИНТЕРА ДЛЯ ТЕРМОТРАНСФЕРНОЙ ПЕЧАТИ
    public static String[] COM_1={"Порт для <Ручной сканер.Станция>","Порт для <Многоплоскостной.Станция>"};  //настройка СОМ портов назначение
    public static String[] COM_2={"",""};  //         //настройка СОМ портов имя

    public static String FILE_LABEL2= V.CONFIGS_DIRECTORY + "Print_Label.mem"; //ФАЙЛ НАСТРОЙКИ ПРИНТЕРОВ ДЛЯ ЭТИКЕТОК
    public static String FILE_COM2= V.CONFIGS_DIRECTORY + "COM.mem"; //ФАЙЛ НАСТРОЙКИ ПРИНТЕРОВ ДЛЯ ЭТИКЕТОК


    /**
     * НАСТРОЙКИ  В ФАЙЛ  ГЛОБАЛЬНЫЕ ПЕРЕМЕННЫЕ
     */
    public static void SAVE_FILE_APL(int nfile){
      if (nfile==0 || nfile==1) {
          P.SAVETOMEM(Config_APL, new String[]{idConfig," ",FF.STR(V.FONT_MENU)});
      }
      if (nfile==0 || nfile==2) {
          P.SAVETOMEM(Var_Apl_ud.FILE_LABEL2, Var_Apl_ud.PRINT_LABEL2);
      }
        if (nfile==0 || nfile==3) {
            P.SAVETOMEM(FILE_COM2, Var_Apl_ud.COM_2);
        }



    }

    /**
     * НАСТРОЙКИ  ИЗ ФАЙЛА В ГЛОБАЛЬНЫЕ ПЕРЕМЕННЫЕ
     */
    public static void RESTORE_FILE_APL(int nfile){
        if (nfile==0 || nfile==1) {
            if (!FF.FILE(Config_APL)) {  //НАСТРОЙКА ПЕРЕМЕННЫХ
                SAVE_FILE_APL(1);
            }
            String[] anew = P.RESTOREMEM(Config_APL, 2);
            assert anew != null;
            idConfig = anew[0];
            idStation = anew[1];

            //  if (anew.length>2 )   {        V.FONT_MENU=FF.VAL(anew[2]);}
        }
        if (nfile==0 || nfile==2) {
            if (!FF.FILE(FILE_LABEL2)) {  //НАСТРОЙКА ПЕЧАТИ ЭТИКЕТОК
                SAVE_FILE_APL(2);
            }
            //VS.PRINT_LABEL2
            String[] anew = P.RESTOREMEM(FILE_LABEL2, 2);
            for (int i = 0; i < PRINT_LABEL2.length && i < Objects.requireNonNull(anew).length; i++) {
                PRINT_LABEL2[i] = anew[i];
            }
        }
            if (nfile==0 || nfile==3) {
                if (!FF.FILE(FILE_COM2)) {  //НАСТРОЙКА ПОРТОВ
                    SAVE_FILE_APL(3);
                }
                String[]  anew  = P.RESTOREMEM(FILE_COM2,2);
                for (int i = 0; i<COM_2.length&&i< Objects.requireNonNull(anew).length; i++) {
                    COM_2[i]=anew[i];
                }

        }


    }

    /**
     * Вызов формы справочника для выбора значения
     * @param form - объкт формы источника вызова
     * @param name - имя поля
     * @param formFrom - имя вызываемой формы
     * @param pole      - имя аоля импорта значения
     */
    public static Object DBLCLICK_ALL(Formr form, String name, String formFrom, String pole) {
            form.VALIDON = false;
            P.DOFORM(formFrom, 1);
            form.VALIDON = true;
            if (V.PARAMOT == null) {
                return null;
            }
            if (name!=null) {
                form.GETF(name).SETVALUE(A.GETVAL(pole));
            }
            return A.GETVAL(pole);
    }

    /**
     * Валидация введенного значения с заполнением найденных данных
     * @param form - текущая форма
     * @param sele - запрос проверки
     * @param param - поля для заполнения
     * @param out   - поля источники заполнения
     * @return - false при ошибке выполнения
     */
    public static boolean VALID_ALL(Formr form, String sele , String[] param, String[] out) {
        String AL="UD";
        if   (!form.VALIDON) {return true;}
            P.SQLEXECT(sele, AL);
            if (A.RECCOUNT(AL) == 0) {
                P.MESSERR("Значение не найдено !");
                return false;
            }
        for (int i=0;i<param.length;i++) {
            form.GETF(param[i]).SETVALUE(A.GETVAL("UD."+out[i]));
        }
        return true;
        }

    /**
     * Выполнение запроса на web server , получение строки формата json и показ рузультата
     * @param in - входной url
     * @return  json ответа
     */
    public static String web_ffm_s_all(String in) {
        String url = A.GETVALS("CONFIG.http_host") + ":" + A.GETVALS("CONFIG.http_port") + "/FFM_S?";
        return web_ffm_s_all(url,in);
    }

    /**
     * Выполнение запроса на web server , получение строки формата json и показ рузультата
     * @param url - адрес сервера
     * @param in - входной url
     * @return
     */
    public static String web_ffm_s_all(String url, String in){
        try {
            in= URLEncoder.encode( in, "UTF-8" );
        } catch (UnsupportedEncodingException e) {
            P.MESSERR("Ошибка кодирования URL /n"+e.toString());
            return null;
        }
        String out= P.WEB_GET(url+in,"","");
        if (out.isEmpty() || out.contains("@ERR")) {
            return null;
        }
        ClassJson.web_out jout=null;
        try {
            jout = new ObjectMapper().readValue(out, ClassJson.web_out.class);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
            return null;
        }
        if (jout.status==1) {
            P.MESSERR(jout.error);
            return null;
        }

//        P.MESS(str);

        return web_out_msg(out);
    }

    public static String web_out_msg(String out){
        JSONObject json = null;
        try {
            json = new JSONObject(out); // мой json в виде строки
        } catch (Exception e) {
            P.MESSERR("Внимание!!!! Формат не соответствует формату JSON \n" + out);
            //не json
            return null;
        }
        String str="";
        if (json.optInt("status",1)==1) { //ошибка
            str = str+"    ОШИБКА"+"\n";
            str = str + json.optString("error", "Ошибка сообщения error") + "\n";
        } else {
            str = str+"    ВЫПОЛНЕНО"+"\n";
        }
        str=str+json.optString("mess","Ошибка сообщения mess")+"\n";
        str=str+json.optString("data","Ошибка сообщения data")+"\n";

    return str;
    }




}