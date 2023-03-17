/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package forms;


import elements.*;
//import com.lacit.old.Mqtt;
import java.util.ArrayList;
import prg.FF;
import prg.P;
import prg.V;

/**
 *
 * @author Hit
 */
public class MQTT_TEST extends Formr {
    public String FILEMEM="MQTT_TEST.MEM";
    public String[] REST=  P.RESTOREMEM(FILEMEM, 4);
    public String SERVER=REST[0];
    public String TOPIC_PUB=REST[1];
    public String TOPIC_SUB=REST[2];
//    public Mqtt CLIENT;
    public String b21=" Соединение   ";
    public String b22="Разъединение";
    public MQTT_TEST() {
        super("MQTT_TEST", "Тест протокола обмена MQTT", 500, 300); //Вызов конструктора от базового класса FormMod}
    }

    @Override
    public void LOAD_OBJ() { //вызывается из конструктора
        if (SERVER.equals("")) {
            SERVER="tcp://172.30.0.217:1883";
        }
        if (TOPIC_PUB.equals("")) {
            TOPIC_PUB="system/mytopicRKV";
        }
        if (TOPIC_SUB.equals("")) {
            TOPIC_SUB="system/mytopicRKV";
        }
        
        int i=0;
i++;    L[i] = P.addobjL(this, "LSERVER", "URL Сервера :"); 
        F[i] = P.addobjF(this, "SERVER", SERVER, 300, 30);
i++;    L[i] = P.addobjL(this, "LTOPIC_PUB", "Имя топика публикации:");
        F[i] = P.addobjF(this, "TOPIC_PUB", TOPIC_PUB, 300, 30);
i++;    L[i] = P.addobjL(this, "LTOPIC_SUB", "Имя топика подпискии:");
        F[i] = P.addobjF(this, "TOPIC_SUB", TOPIC_SUB, 300, 30);
i++;    L[i] = P.addobjL(this, "LMSG", "Послать  сообщение:");
        T[0] = P.addobjT(this, "MSG", REST[3], 300, 300); //
i++;    L[i] = P.addobjL(this, "LMSGR", "Получено  сообщение:");
        T[1] = P.addobjT(this, "MSGR", "", 300, 300);
        
        
        B[1] = P.addobjB(this, "B1", "Сохранить", "Записать изменения конфигурации");
        B[2] = P.addobjB(this, "B2", b21, "Соединение с сервером MQTT");
        B[3] = P.addobjB(this, "B3", "Подписаться", "Послать  сообщение на подписку и получение сообщений");
        B[4] = P.addobjB(this, "B4", "Опубликовать", "Послать  сообщение на публикацию сервером MQTT");
        B[5] = P.addobjB(this, "B5", "Очистить", "Очистить окно принимаемых данных");
        B[6] = P.addobjB(this, "B6", "Класс", "Создать класс на основе текущего json в буфер");
        
        B[3].setEnabled(false);
        B[4].setEnabled(false);

    }

    @Override
    public void LOC_ABOUT() {//Расположение объектов относительно друг друга

    LOCOBJR=null; LOCOBJD=null; int xy=10;
    locd(GETL("LSERVER"),xy);  locr(GETF("SERVER"),0) ;          
    locd(GETL("LTOPIC_PUB"),xy);  locr(GETF("TOPIC_PUB"),0) ;          
    locd(GETL("LTOPIC_SUB"),xy);  locr(GETF("TOPIC_SUB"),0) ;          
    //locd(GETL("LMSG"),xy);  locr(GETE("MSG"),0) ;          
    //locd(GETL("LMSGR"),xy);  locr(GETE("MSGR"),0) ;          

    locate(GETL("LMSG"), null, V.LOC_LEFT, 10, GETL("LTOPIC_SUB"), V.LOC_DOWN, 20);
    locate(GETL("LMSGR"), null, V.LOC_RIGHT, 10, GETL("LTOPIC_SUB"), V.LOC_DOWN, 20);
        if (T[0].SCROLL!=null) {
            T[0].SCROLL.setBounds(10, GETL("LMSG").getY()+GETL("LMSG").height+10, getWidth()/2-20,getHeight()-GETL("LMSG").getY()-100);
        }        
        if (T[1].SCROLL!=null) {
            T[1].SCROLL.setBounds(T[0].SCROLL.getWidth()+10, GETL("LMSG").getY()+GETL("LMSG").height+10, getWidth()/2-20,getHeight()-GETL("LMSG").getY()-100);
        }        
        
      
    
    locate(GETB("B1"), null, V.LOC_LEFT, 10, null, V.LOC_DOWN, 0);
    locate(GETB("B2"),GETB("B1"), V.LOC_RIGHT, 10, null, V.LOC_DOWN, 0);
    locate(GETB("B3"),GETB("B2"), V.LOC_RIGHT, 10, null, V.LOC_DOWN, 0);
    locate(GETB("B4"),GETB("B3"), V.LOC_RIGHT, 10, null, V.LOC_DOWN, 0);
    locate(GETB("B6"),GETB("B4"), V.LOC_RIGHT, 10, null, V.LOC_DOWN, 0);
    
    locate(GETB("B5"),null, V.LOC_RIGHT, 10, null, V.LOC_DOWN, 0);

        

    }

    @Override
    public void DESTROY() {
   //     CLICK_ALL("B1");  // сохранить
//        if (CLIENT!=null) {
 //        CLIENT.DISCONNNECT();
  //      }
        super.DESTROY(); //To change body of generated methods, choose Tools | Templates.
    }
    
          @Override
    public void EVENT(String topic,String text) {// вызывается при получении 
        String str=GETT("MSGR").getText()+"\n"+FF.DATETIMES()+"\n"+topic+"\n"+text;
        GETT("MSGR").setText(str);
        GETT("MSGR").setCaretPosition(str.length());
    }

    
    @Override
    public void CLICK_ALL(String name) {//нажатие мышки на объекты формы
        if ("B1".equals(name)) {
        P.SAVETOMEM(FILEMEM,new String[]{GETF("SERVER").getText(),GETF("TOPIC_PUB").getText(),GETF("TOPIC_SUB").getText(),GETT("MSG").getText()});
        }
        
        if ("B2".equals(name)) {
/*            
           if (GETB(name).getText().equals(b21)){ //СОЗДАНИЕ ОБЪЕКТА  УСТАНОВКА СОЕДИНЕНИЯ
             CLIENT= new Mqtt(GETF("SERVER").getText(),GETF("TOPIC_PUB").getText(),GETF("TOPIC_PUB").getText() ) {
             @Override
             public void EVENT(String topic, String MSG) {
                 THISFORM.EVENT(topic,MSG);
             }
         };
         if  (!CLIENT.CONNNECT() ) {             CLIENT=null;             return;         }
               B[2].setText(b22);
               B[3].setEnabled(true);
               B[4].setEnabled(true);
               
        }else { //разъединить
               if (CLIENT!=null) {         CLIENT.DISCONNNECT();        }
               B[2].setText(b21);
        B[3].setEnabled(false);
        B[4].setEnabled(false);
             }
*/            
        }
        if ("B3".equals(name)) { // подписки
//         CLIENT.SUBSCRIBE(GETF("TOPIC_SUB").getText());
        }
        
        if ("B4".equals(name)) { // публикации
  //       CLIENT.SEND(GETT("MSG").getText());
        }
        if ("B5".equals(name)) { // очистить
         GETT("MSGR").setText("");
        }
        if ("B6".equals(name)) { // json в класс
            
//           Gson gson = new Gson();
//           prg.Cj.CLASS4 murzik = gson.fromJson(GETT("MSG").getText(), prg.Cj.CLASS4.class);
          // prg.Cj.CLASS4 r = new prg.Cj.CLASS4();
           
          // System.out.println(murzik.toString());
            P.DOCORRECT("Введите имя класса",new Object[]{"Название:",V.TYPE_CHAR,"","C0001_"});
            if (V.PARAMOT == null || V.PARAMOT[0].equals("F")) {
                return;
                        };
        String STRIN=FF.ALLCLEAR(GETT("MSG").getText()); //ЧИСТММ ОТ ПРОБЕЛОВ И КОРЕТКИ                    
        String STROUT=TO_CLASS(STRIN,0,V.PARAMOT[1]);
        System.out.println(STROUT);
        FF._CLIPTEXT(STROUT);
        //prg.Cj.CLASS4 r= Cj.CLASS4(); 
        }
    }
/**
 * 
 * @param STR - ТЭГ JSON
 * @param CLASS_TEK - НОМЕР ТЕКУЩЕГО КЛАССА
 */
public String TO_CLASS_OLD(String STR,int CLASS_TEK,String NAME) {// 
   //CLASS_TEK=0; //НОМЕР ТЕКУЩЕГО КЛАССА
  int CLASS_NOM=CLASS_TEK; //НОМЕР КЛАССА
  String STROUT="";
  char[] STRIN;
  //HashMap CLASSS = new HashMap<>()            ; // СПИСОК СЕКЦИ Й ДЛЯ ОБРАЗОВАНИЯ КЛАССА
  ArrayList ACLASS_NOM = new ArrayList();
  ArrayList ACLASS = new ArrayList();
  
   //String STR=GETT("MSG").getText(); //ИЗ ПОЛЯ ПУБЛИКАЦИИ
  
  STR=FF.SUBSTR(STR,2,STR.length()-2); // УБИРАЕМ ПЕРВЫЙ И ПОСЛЕДНИЙ { }
  while (FF.AT("}",STR)>0) { // 
  STRIN=STR.toCharArray(); // В МАССИВ CHAR
  int AT1=0,AT2=0; //ПОЗИЦИИ В СТРОКЕ
  AT2=FF.AT("}",STR); // конец первого встроенного блока
  int i=AT2-1;
  while (STRIN[i]!='{' && i>=0) { //ищем начало первого встроенного блока
      i--;              }  //идем назад
  AT1=i+1; //начало первого встроенного блока
  CLASS_NOM--;  //ИДЕНТИФИКАТОР КЛАССА        
  ACLASS.add(FF.SUBSTR(STR,AT1,AT2-AT1+1)); //записываем пакет для создания подкласса
  ACLASS_NOM.add(CLASS_NOM);
  STR=FF.SUBSTR(STR,1,AT1-1)+"~new "+NAME+CLASS_NOM+"()"+FF.SUBSTR(STR, AT2+1); // заменяем блок подкоасса ссылкой ~~плюс  номер класса
  }
  STRIN=STR.toCharArray();
  //СОЗДАЕМ КЛАСС
  //CLASS_NOM--;  //ИДЕНТИФИКАТОР КЛАССА 
  String POLE="";
  String TYPE="int"; //  ТИП ПОЛЯ КЛАССА
  String VAL="";// ЗНАЧЕНИЕ ПОЛЯ
  STROUT="public class "+NAME+CLASS_TEK+"() {"+"\n";
  int i=0;
 while (i<STRIN.length) {
 if (STRIN[i]=='"') { // НАЧАЛО НАЗВАНИЯ ПОЛЯ "msgtype":"request",
     POLE="";     i++; //ПЕРЕСКАКИВАЕМ "
     while (i<STRIN.length && STRIN[i]!='"') {//пока не конец названия поля
         POLE=POLE+STRIN[i]; // название поля
         i++;
     } // вторые ковычки
     i++; // проходим ковычки 
if (STRIN[i]==':')      i++; // проходим : 
switch (STRIN[i]) { //определение типа данных или класс
  case '"':
     TYPE="String";
    break;     
  case '~':
     //TYPE="CLASS"+FF.SUBSTR(STR, 10, 1); // CLASS плюс номер класса
     TYPE=NAME+STRIN[i+5+NAME.length()]; //  плюс номер класса
     
     i++; // проходим ~
    break;     
   default:
     TYPE="int";
}
 VAL="";
 while (i<STRIN.length && STRIN[i]!=',') {//пока не запятая или конец блока
     VAL=VAL+STRIN[i];
     i++; // дальше 
 }
   STROUT=STROUT+"  public "+TYPE+" "+POLE+"="+VAL+";\n"    ; // формируем строку класса объявления переменнных    
 
 } //название+значение если начинается с "
     i++; //проходим
}
//  public MqttRequest() {    }
 STROUT=STROUT+"public "+NAME+CLASS_TEK+"() { } "+";\n"    ;
 STROUT=STROUT+"  } "+";\n\n"    ;
 for (int j=0;j<ACLASS_NOM.size();j++) {
    String CLASS=(String)ACLASS.get(j);
    STROUT=STROUT+TO_CLASS(CLASS,(int)ACLASS_NOM.get(j),"CLASS"); 
 }

return STROUT;

}
    
public String TO_CLASS(String STR,int CLASS_TEK,String NAME) {// 
   //CLASS_TEK=0; //НОМЕР ТЕКУЩЕГО КЛАССА
  int CLASS_NOM=CLASS_TEK; //НОМЕР КЛАССА
  String STROUT="";
  char[] STRIN;
  //HashMap CLASSS = new HashMap<>()            ; // СПИСОК СЕКЦИ Й ДЛЯ ОБРАЗОВАНИЯ КЛАССА
  ArrayList ACLASS_NOM = new ArrayList();
  ArrayList ACLASS = new ArrayList();
    //String m1="[",m2="]"; 
    //STR=FF.REPLACE(STR,'[', '{');
    //STR=FF.REPLACE(STR,']', '}');
  
   //String STR=GETT("MSG").getText(); //ИЗ ПОЛЯ ПУБЛИКАЦИИ
  
  //STR=FF.SUBSTR(STR,2,STR.length()-2); // УБИРАЕМ ПЕРВЫЙ И ПОСЛЕДНИЙ { }
  while (FF.AT("}",STR)>0) { // 
  STRIN=STR.toCharArray(); // В МАССИВ CHAR
  int AT1=0,AT2=0; //ПОЗИЦИИ В СТРОКЕ
  AT2=FF.AT("}",STR); // конец первого встроенного блока
  int i=AT2-1;
  while (STRIN[i]!='{' && i>=0) { //ищем начало первого встроенного блока
      i--;              }  //идем назад
  AT1=i+1; //начало первого встроенного блока
  CLASS_NOM++;  //ИДЕНТИФИКАТОР КЛАССА        
  ACLASS.add(FF.SUBSTR(STR,AT1,AT2-AT1+1)); //записываем пакет для создания подкласса
  ACLASS_NOM.add(CLASS_NOM);
  STR=FF.SUBSTR(STR,1,AT1-1)+"~new "+NAME+CLASS_NOM+"()"+FF.SUBSTR(STR, AT2+1); // заменяем блок подкоасса ссылкой ~~плюс  номер класса
  }
//  public MqttRequest() {    }
  STROUT="// Формирование классов из текста формата json RKV "+FF.DATETIMES()+"\n";
 for (int j=ACLASS_NOM.size()-1;j>=0;j--) {
    String CLASS=(String)ACLASS.get(j);
   CLASS_TEK=(int)ACLASS_NOM.get(j) ;
  STROUT=STROUT+"//Формирование класса для блока :\n";
  STROUT=STROUT+"//"+CLASS+"\n";  
    
    
    //БЛОК ПОЛЕЙ
   CLASS=FF.SUBSTR(CLASS,2,CLASS.length()-2); // УБИРАЕМ ПЕРВЫЙ И ПОСЛЕДНИЙ { }
   STRIN=CLASS.toCharArray();
  //СОЗДАЕМ КЛАСС
  //CLASS_NOM--;  //ИДЕНТИФИКАТОР КЛАССА 
  String POLE="";
  String TYPE="int"; //  ТИП ПОЛЯ КЛАССА
  String VAL="";// ЗНАЧЕНИЕ ПОЛЯ
  STROUT=STROUT+"public class "+NAME+CLASS_TEK+" {"+"\n";
  int i=0;
 while (i<STRIN.length) {
 if (STRIN[i]=='"') { // НАЧАЛО НАЗВАНИЯ ПОЛЯ "msgtype":"request",
     POLE="";     i++; //ПЕРЕСКАКИВАЕМ "
     while (i<STRIN.length && STRIN[i]!='"') {//пока не конец названия поля
         POLE=POLE+STRIN[i]; // название поля
         i++;
     } // вторые ковычки
     i++; // проходим ковычки 
if (STRIN[i]==':')      i++; // проходим : 
switch (STRIN[i]) { //определение типа данных или класс
  case '"':
     TYPE="String";
    break;     
  case '~':
     //TYPE="CLASS"+FF.SUBSTR(STR, 10, 1); // CLASS плюс номер класса
     TYPE=NAME+STRIN[i+5+NAME.length()]; //  плюс номер класса
     
     i++; // проходим ~
    break;     
   default:
     TYPE="int";
}
 VAL="";
 while (i<STRIN.length && STRIN[i]!=',') {//пока не запятая или конец блока
     VAL=VAL+STRIN[i];
     i++; // дальше 
 }
   STROUT=STROUT+"  public "+TYPE+" "+POLE+"="+VAL+";\n"    ; // формируем строку класса объявления переменнных    
 
 } //название+значение если начинается с "
     i++; //проходим
}

 
 
 STROUT=STROUT+"public "+NAME+CLASS_TEK+"() { } "+"\n"    ;
 STROUT=STROUT+"  } "+"\n\n"    ;
 
    
 //   
    //STROUT=STROUT+TO_CLASS(CLASS,(int)ACLASS_NOM.get(j),"CLASS"); 
 }

return STROUT;

}
    








}//////////////////////
