package forms;
//http://172.30.0.147:8001/MES_R?code=20&date_format=dd.MM.yyyy&dateot=14.10.2020&dateto=14.10.2020&kplot=114 загрузить артикуд  2014000
//http://172.30.0.228:8000/api/v2/tasks   - запрос ко мне на список заданий в виде json
//http://172.30.0.94/#/ - web страница
//http://172.30.0.228:8000/docs - все ссылки
//2014000 16.01.2021  14.10.2020
//1916255 16.08.2021
//1734010 19.03.2021 женские размеры
//526022  16.03.2021
//1625000 12.08.2021
//524008  01.09.2021 
//418146/2 11.04.2022  2022 15 неделя
//18.04.2022-21.04.2022    16 неделя
        
/*
delete from d_task ;
delete from d_task_d ;
delete from d_data ;
delete from s_drive3 ;
delete from s_drive2 ;
delete from s_drive1 ;
delete from d_taskp4 ; 
delete from d_taskp3 ; 
delete from d_taskp2 ; 
delete from d_taskp1 ;
delete from d_data where art='2014000';
delete from s_drive1 where art='2014000';
delete from d_task where art='2014000' ;

для technological_db_mes_dev смотреть каккие  есть артикула
select m.name model, al.name art, sl.size size from dev.article_list al left join dev.model m on al.model_id = m.id left join dev.article a on a.article_list_id = al.id left join dev.detail_list dl on dl.id = a.detail_list_id left join dev.size_list sl on sl.id = dl.size_id
where al.name='526022 t'
group by model, art, sl.size
order by art,size
или
select * from article_v where art='526050'
http://172.30.0.225:8082/checkModelArt?model=526050&art=26053 q
*/
import aplclass.KafkaServer;
import elements.*;
import com.lacit.json_class.ClassJson;
import org.json.JSONObject;
import prg.A;
import prg.FF;
import prg.P;
import prg.V;

public class st_zakaz_import extends Formr {
    public String FILEMEM="st_zakaz_import.mem";
    public String DATED=P.P_SQL(FF.DATE());
    public String YEAR="0";
    public String WEEK="'0'";
    public String DAY="'0'";
    public String YEAR1="0";
    public String WEEK1="'0'";
    public String DAY1="'0'";
    
    String AL0 = "st_zakaz_import0";
    String AL1 = "st_zakaz_import1";
    String AL2 = "st_zakaz_import2";
    String AL3 = "st_zakaz_import3";
    String DATE_R = " ";
    public String WHERE1  = " A.DATED>=SYSDATE-30 ";
    public String WHERE2  = " NOT B.WEEKF IS NULL ";
    public String WHERE  = WHERE1;
    public boolean PRWHERE  = false;
    public KafkaServer BROKER;
    public String PUB=" "; // КУДА ПОСЫДАТЬ ЗАПРОСЫ 
    public String SUB="/system/mytopicMES_R999/";    //ПОДПИСКА ПОЛУЧЕНИЯ ОТВЕТОВ
    
    public st_zakaz_import() {
        super("st_zakaz_import", "Импорт данных по запуcка от внешней системы ERP", 900, 500);
        ENABLE_PRINT = true;
            PUB= A.GETVALS("CONFIG.KAFKA_SUB") ;
            SUB=PUB+"_ANSWER";
      //  BROKER= VMES.GetKafka(THISFORM,SUB);
    }

    @Override
    public void LOAD_OBJ() { //вызывается из конструктора
    String[] REST=  P.RESTOREMEM(FILEMEM, 1);        
int i=-1;        
 i++; L[i]=P.addobjL(this,"LDATED", "Дата запуска:");  L[i].SETICON();
      F[i]=P.addobjF(this,"DATED", "", 100, 30); 
      F[i].SETTYPE(V.TYPE_DATE);      // ;
 i++; F[i]=P.addobjF(this,"INFO", "", 600, 30); 
      F[i].SETREADONLY(true);
      
      B[4] = P.addobjB(this, "B4", "Импорт списка заказов по дате запуска", "Загрузить заказы по выбранной дате запуска для предварительного выбора");
      
        B[0] =P.addobjB(this, "B0", "Изменить по неделям", "Ввод нового кода участка  для выбранных недель"); 
        B[1] =P.addobjB(this, "B1", "Изменить по заказам", "Ввод новой даты запуска для выбранных заказов"); 
        
        G[0] = P.addobjG(this, AL0, 1, 1, 880, 500);  //
        G[1] = P.addobjG(this, AL1, 1, 1, 880, 500); //
        G[2] = P.addobjG(this, AL2, 1, 1, 880, 500); //
        G[3] = P.addobjG(this, AL3, 1, 1, 880, 500); //
        
        B[4].setEnabled(V.USER_ADMIN>=3 || P.VALID_MENUD("101"));
        
        B[0].setEnabled(V.USER_ADMIN>=3 || P.VALID_MENUD("117"));
        B[1].setEnabled(B[0].isEnabled());
        if (!FF.isDATE(REST[0])) {
            REST[0]=FF.DATES();
        }
        GETF("DATED").SETVALUE(FF.DATE(REST[0]) );
        VISIBLE(0);        
    }

 public void VISIBLE(int VID) {
     GETB("B0").setVisible(false);
     GETB("B1").setVisible(false);
     
     return;
     /*
     if (VID==0) { //НАЧАЛО
        G[0].SCROLL.setVisible(false);         
        G[1].SCROLL.setVisible(false);        
     }
     if (VID==1) { //ВЫБРАНЫ АРТИКУЛА
        G[0].SCROLL.setVisible(true);         
        G[1].SCROLL.setVisible(true);        
     }
        GETB("B0").setVisible(G[0].SCROLL.isVisible());        
        GETB("B1").setVisible(G[0].SCROLL.isVisible());        
     */
 }
    
    public void TABLEPROP(Gridr GRID) {//Свойства грида выполняется в P.addobjG
        GRID.VIEWRECNO = 0; //не показывать номер записи в первой колонке -0
        GRID.RESTORECOL = 1;//не восстанавливать размеры -0 
        GRID.ALIAS = GRID.getName();     //ИМЯ ГРИДА И АЛИАС СОВПАДАЮТ 
        //GRID.FREAD=GRID.getName()+"_K";//форма корректуры
        GRID.ENABLE_DEPLOY = false;  //вызов другой формы спецификации
        GRID.ENABLE_REFRESH=true; //разрешено включить автообновление
        GRID.QUERY_MESS=false;
        if (GRID.getName().equals(AL1)) {
            GRID.HEADERH=80;
        }
      if (GRID.getName().equals(AL0)) {
       GRID.SETLOCATEFOR("DATED");
      } 
        
    }

    @Override
    public void PREV_INITCOLUMN(Gridr GRID) {//Формирование массива для таблицы шапки и колонок , если несколько то по имени таблицы
        if (GRID.getName().equals(AL0)) {
         String C[]={"Дата запуска","Кол-во пар","Заказов","Партий"};
         String F[]={"DATED","KOL","KOLZ","KOLP"};
         int S[]={90,55,56,56};
            V.CAPTION = C;
            V.FIELD = F;
            V.FSIZE = S;
        }
        if (GRID.getName().equals(AL1)) {
         String C[]={"Выбор","Модель","Артикул","Смена","Кол-во пар","Заказов","Дата"};
         String F[]={"BIT_SELE","MODEL","ART","SMENA","KOL","KOLZ","DATED"};
         int S[]={45,74,80,47,55,56,80};
            V.CAPTION = C;
            V.FIELD = F;
            V.FSIZE = S;
        }
        
        if (GRID.getName().equals(AL2)) {
         String C[]={"Выбор","Заказ","Кол-во партий","Кол-во пар"};
         String F[]={"BIT_SELE","ORDERS","KOLP","KOL"};
         int S[]={45,106,84,47};
            V.CAPTION = C;
            V.FIELD = F;
            V.FSIZE = S;
        }
        if (GRID.getName().equals(AL3)) {
         String C[]={"Выбор","Задание","Размер","Партия","Кол-во пар","Получение задания","Начало валидации","Завершение валидации","Статус вал-и","Предосмотр для запуска","Передан на запуск","Подтверждение передачи"};
         String F[]={"BIT_SELE","TASK","ASIZE","PART","COUNT","date_s","date_valid_start","date_valid_end","status_valid","date_view","date_exp","date_exp_confirm"};
         int S[]={45,60,50,84,47,124,124,128,45,131,150,150};
            V.CAPTION = C;
            V.FIELD = F;
            V.FSIZE = S;
        }
        
        
    }

    
    @Override
    public String PREV_QUERY(Gridr GRID) {//Формирование строки запроса
        WHERE="";
        WHERE =WHERE +" A.KPLOT="+A.GETVALSQL("CONFIG.KPLOT") ;
        if (GRID.getName().equals(AL0)) {
            V.SELE = "SELECT A.DATED,COUNT(DISTINCT A.orders) AS KOLZ,COUNT(DISTINCT A.part) AS KOLP,SUM(A.count) AS KOL\n" +
                      "FROM d_task A\n" +
                      "WHERE  "+WHERE+"  \n"+             
                       "GROUP BY A.DATED ORDER BY A.DATED DESC";
        }
        if (GRID.getName().equals(AL1)) {
            WHERE =WHERE +" AND A.DATED="+A.GETVALSQL(AL0+".DATED") ;
            
            V.SELE = "SELECT 'F' AS BIT_SELE,A.DATED,A.ART,A.MODEL,A.SMENA,COUNT(DISTINCT A.orders) AS KOLZ,COUNT(DISTINCT A.part) AS KOLP,SUM(A.count) AS KOL\n" +
                      "FROM d_task A\n" +
                      "WHERE  "+WHERE+"  \n"+             
                       "GROUP BY A.DATED,A.ART,A.MODEL,A.SMENA";
            
//          FF._CLIPTEXT(V.SELE);
             
        }
        if (GRID.getName().equals(AL2)) {
            V.SELE = "";
            V.SELE = "SELECT 'F' AS BIT_SELE,A.DATED,A.ART,A.MODEL,A.SMENA,A.ORDERS,COUNT(DISTINCT A.part) AS KOLP,SUM(A.count) AS KOL \n" ;
             V.SELE=V.SELE+"FROM d_task A"+"\n";
             V.SELE=V.SELE+"WHERE  "+WHERE+"  \n";             
             V.SELE=V.SELE+" AND A.DATED="+A.GETVALSQL(AL0+".DATED")+" AND  A.ART="+A.GETVALSQL(AL1+".ART")+" AND A.MODEL="+A.GETVALSQL(AL1+".MODEL")+" AND A.SMENA="+A.GETVALSQL(AL1+".SMENA")+ "  \n";  //
             V.SELE=V.SELE+"GROUP BY A.DATED,A.ART,A.MODEL,A.SMENA,A.ORDERS "+"\n";             
             V.SELE=V.SELE+"ORDER BY ORDERS  "+"\n";             
        }
        
        if (GRID.getName().equals(AL3)) {
            V.SELE = "";
             V.SELE=V.SELE+"SELECT 'F' AS BIT_SELE,A.*"+"\n";
             V.SELE=V.SELE+"FROM d_task A"+"\n";
             V.SELE=V.SELE+"WHERE  "+WHERE+"  \n";             
             V.SELE=V.SELE+" AND  A.ORDERS="+A.GETVALSQL(AL2+".ORDERS")+" AND A.ART="+A.GETVALSQL(AL1+".ART")+"  \n";  //
             V.SELE=V.SELE+"ORDER BY TASK DESC "+"\n";             
        }
        return V.SELE;
    }

    @Override
    public String PREV_QUERY_REC(Gridr GRID) {//Формирование строки запроса
        if (GRID.getName().equals(AL1)) {
            V.SELE = "";
             V.SELE=V.SELE+"SELECT 'F' AS BIT_SELE,A.DATED,A.ART,A.ZAKAZ,A.SL_CODE,A.DAYF,A.KPLOT,SUM(A.KOL) AS KOL"+"\n";
             V.SELE=V.SELE+"FROM S_PR_ZAKAZ_DAYF_V A"+"\n";
             V.SELE=V.SELE+"LEFT JOIN ST_ZAKAZ_START B ON A.ZAKAZ=B.ZAKAZ"+"\n";
             V.SELE=V.SELE+"WHERE A.ZAKAZ="+A.GETVALSQL(AL0+".ZAKAZ")+" "+"\n";
             V.SELE=V.SELE+"ORDER BY A.ZAKAZ DESC,A.ART "+"\n";
        }
        
        return V.SELE;
    }
    
    @Override
    public void LOC_ABOUT() {//Расположение объектов относительно друг друга
 LOCOBJR=null; LOCOBJD=null; int xy=10;
  locd(GETL("LDATED"),xy);  locr(GETF("DATED"),0) ; 
  locr(GETB("B4"),xy);  locr(GETF("INFO"),xy) ;          
  
        
       int y1=GETB("B4").getY()+GETB("B4").height+20;
        
         if (G[0].SCROLL!=null) {
            G[0].SCROLL.setBounds(0, y1, this.getWidth()/20*5, this.getHeight()-y1-40);
         }        
         int x1=G[0].SCROLL.getWidth()+1;
         if (G[1].SCROLL!=null) {
            G[1].SCROLL.setBounds(x1, y1, this.getWidth()/20*9-5, (this.getHeight()-y1)/10*3);
         }        
         int x2=x1+G[1].SCROLL.getWidth()+1;
         if (G[2].SCROLL!=null) {
            G[2].SCROLL.setBounds(x2, y1, this.getWidth()/20*6-10, (this.getHeight()-y1)/10*3);
         }        
         int y3=y1+G[2].SCROLL.getHeight();
         if (G[3].SCROLL!=null) {
            G[3].SCROLL.setBounds(x1, y3, this.getWidth()-x1-20, (this.getHeight()-y1)/10*7-40);
         }        
 
  LOCOBJR=G[0].SCROLL; LOCOBJD=G[1].SCROLL; xy=10;
  locd(GETB("B0"),xy); locr(GETB("B1"),xy);
    }

    @Override
    public void OPEN() {
        super.OPEN();
    //    G[0].SETDYNAMICCOLOR(2, "#KOLF#>0" + V.COLOR_CONDITION);
     //   G[1].SETDYNAMICCOLOR(7, "#YEARF#>0" + V.COLOR_CONDITION);
//        G[2].SETDYNAMICCOLOR(3, "!\" \".equals(#BRAK_NAME#)?new Color(255, 0, 0):new Color(255, 255, 255)");
        G[0].SETFOCUS();

    }
    

    @Override
    public boolean ISEDIT(Gridr GRID, int col) {//Разрешение на корректуру колонки
        return super.ISEDIT(GRID, col); //по умолчанию запроещено false
    }

    @Override
    public void CHANGERECNO(Gridr GRID, int row, int rec) {//выполняется при изменении записи в гриде
        if (GRID.getName().equals(AL0)) {
             //     GETF("DATED").SETVALUE(A.GETVAL(AL0+".DATED"));
            QUERY(G[1]);
        //    if (G[0] != null) {                G[0].SETFOCUS();            }
        }
        if (GRID.getName().equals(AL1)) {
            QUERY(G[2]);
        }
        if (GRID.getName().equals(AL2)) {
            QUERY(G[3]);
        }

    }

        @Override
        public void EVENT(String topic,String text) {// вызывается при получении 
                  JSONObject json = new JSONObject(text); // мой json в видео строки    
                  String data=(String)json.get("data");
                  String code=(String)json.get("code");
                  String error=(String)json.get("error");
                  if (!error.trim().isEmpty()) {
                    //  P.MESSERR(error);
                     GETF("INFO").setText("ERROR:"+error+" "+FF.DATETIMES());
                      return ;
                  }
               GETF("INFO").setText("Сервисом выполнен запрос на получение данных "+FF.DATETIMES());
            V.SELE=" update d_task set art ='2014000',model ='2014000',asize =42  WHERE art!='1737130'  ;"+"\n";
            if (P.SQLEXECUT(V.SELE)!=true){ 
               P.MESSERR("Ошибка !!!"); ;
            }
            V.SELE=" update d_task set art ='2014000',model ='2014000',asize =42  WHERE art='1737130'  ;"+"\n";
            if (P.SQLEXECUT(V.SELE)!=true){ 
               P.MESSERR("Ошибка !!!"); ;
            }
            
               QUERY(G[0]);
               G[0].SETFOCUS();            
    }
    
      @Override
    public void CLICK_ALL(String name) {//нажатие мышки на объекты формы
        if ("B4".equals(name)) {//РАСЧЕТ  АРТИКУЛОВ
               //  http://service-bw.tomcat.vit.belwest.com:80////MainPostal?ShopId=WEB&Query=045&P1=WEB003~DD.MM.YYYY~16.01.2021~16.01.2021~114
               String kplot=A.GETVALS("CONFIG.kplot") ;
               String url=A.GETVALS("CONFIG.http_host")+":"+A.GETVALS("CONFIG.port_http")+"/MES_R" ;
               String param="?code=20&date_format="+V.MASK_DATE+"&dateot="+GETF("DATED").getText()+"&dateto="+GETF("DATED").getText()+"&kplot="+kplot; 
                      System.out.println(url+param);
              //http://localhost:8001/MES_R?code=20&date_format=dd.MM.yyyy&dateot=16.01.2021&dateto=16.01.2021&kplot=114
               //BROKER.SEND(PUB,THISFORM.getName(), msg);
               GETF("INFO").setText("Отправлен запрос для сервиса на загрузку данных "+FF.DATETIMES());
               GETF("INFO").setText(P.WEB_GET(url+param,"","") );
               V.SELE="";
               //V.SELE=" update d_task set asize=40  WHERE art='2014000' and status_valid=0  ;"+"\n";
               //V.SELE=" update d_task set art ='1916255 new',model ='1916255 new' ,asize=42 WHERE  status_valid=0  ;"+"\n";               
               //V.SELE=" update d_task set art ='1916255 new',model ='1916255 new'  WHERE  status_valid=0  ;"+"\n";               
             //  V.SELE=" update d_task set art ='201400 tn',model ='2014000',asize=42  WHERE  status_valid=0  ;"+"\n";               
              // V.SELE=" update d_task set art ='2014000 tn',model ='2014000',part='T'||substring(part,2)  WHERE  status_valid=0  ;"+"\n";               
              // V.SELE=" update d_task set art ='2014000 nametki.net',model ='2014000 nametki.net',asize=42  WHERE  status_valid=0  ;"+"\n";               
               //V.SELE=" update d_task set art ='2014000 nametki.net',model ='2014000 nametki.net'  WHERE  status_valid=0  ;"+"\n";  //16.01              
               //V.SELE=" update d_task set art ='2014000 viemka',model ='2014000 viemka' ,asize=42 WHERE  status_valid=0  ;"+"\n";               
              // V.SELE=" update d_task set art ='1625000 t',model ='1625000' ,asize=42 WHERE  status_valid=0  ;"+"\n";               
               //V.SELE=" update d_task set art ='526022 t',model ='526020'  WHERE  status_valid=0  ;"+"\n";               
              // V.SELE=" update d_task set art ='1625000 tn',model ='1625000' ,asize=42 WHERE  status_valid=0  ;"+"\n";               
              // V.SELE=" update d_task set art ='1926000',model ='1926000' ,asize=42 WHERE  status_valid=0  ;"+"\n";                              
             //  V.SELE=" update d_task set art ='418146/2',model ='418145/1' ,asize=42 WHERE  status_valid=0  ;"+"\n";                              
             //  V.SELE=" update d_task set art ='418146/2',model ='418145/1'  WHERE  status_valid=0  ;"+"\n";                              
              //  V.SELE=" update d_task set art ='1926000',model ='1926000'  WHERE  status_valid=0  ;"+"\n";                              
             //  V.SELE=" update d_task set art ='418146/2 v',model ='418145/1' ,asize=42 WHERE  status_valid=0  ;"+"\n";                              
             //  V.SELE=" update d_task set art ='418146/2 v',model ='418145/1'  WHERE  status_valid=0  ;"+"\n";                              
             // V.SELE=" update d_task set art ='418146/2 v',model ='418145/1',part='T'||substring(part,2)  WHERE  status_valid=0  ;"+"\n";                              
             //  V.SELE=" delete from d_task  WHERE  part in ('E042357942','E042358343','E042358544')  ;"+"\n";               
             //  V.SELE=V.SELE+" update d_task set art ='2014000 tn',model ='2014000'  WHERE  status_valid=0  ;"+"\n";               
            // V.SELE=" update d_task set art ='526053',model ='526050',asize=42,part='T'||substring(part,2)  WHERE  status_valid=0  ;"+"\n";                              
              //V.SELE=" update d_task set art ='526053',model ='526050',part='T'||substring(part,2)  WHERE  status_valid=0  ;"+"\n";                                          
            //V.SELE=" update d_task set art ='526053 q',model ='526050',asize=42,part='T'||substring(part,2)  WHERE  status_valid=-1  ;"+"\n";                                                
            //V.SELE=V.SELE+"update d_task set status_valid =0 where status_valid=-1";
            //16.05-20.05 23.05-27.05
               if (!V.SELE.equals("") && P.SQLEXECUT(V.SELE)!=true){ 
                 P.MESSERR("Ошибка !!!"); 
               }
               QUERY(G[0]);
               G[0].SETFOCUS();            
        }

/*
        if ("B4_old".equals(name)) {//РАСЧЕТ  АРТИКУЛОВ
            if ( BROKER==null) {
                P.MESSERR("Брокер по обмену не подключен");
                return;
            }
               ClassJson.in_client js = new ClassJson.in_client();
               js.code="1001"; //Запрос на получение списка заказов за период дат
               js.topic=SUB;     //"/system/mytopicMES_R999/";
               js.reqmsg_id=FF.DATETIMESS();
               js.date_format=V.MASK_DATE;
               String path_order=A.GETVALS("CONFIG.path_order") ;
               path_order=path_order.replaceFirst(":1", js.date_format);               //
               path_order=path_order.replaceFirst(":2", GETF("DATED").getText());
               path_order=path_order.replaceFirst(":3", GETF("DATED").getText());               
               String kplot=A.GETVALS("CONFIG.kplot") ;
               path_order=path_order.replaceFirst(":4",kplot);               
               js.data=path_order;       
               //--http://service-bw.tomcat.vit.belwest.com:80////MainPostal?ShopId=WEB&Query=045&P1=WEB003~DD.MM.YYYY~09.03.2020~09.03.2020~114
               String msg=Func.json_from_obj(js);
              // BROKER.SEND(PUB,THISFORM.getName(), msg);
               GETF("INFO").setText("Отправлен запрос для сервиса на загрузку данных "+FF.DATETIMES());
        }
*/

        
       if ("B0".equals(name)) {//ИЗМЕНИТЬ  ПО артикулам недели
            String kplot=P.P_SQL(GETF("KPLOT").getText(),V.TYPE_CHAR);    
            if ( FF.EMPTY(kplot)) {
                P.MESSERR("Не введен код участка");
                return;
            }
            for (int i = 1; i <= A.RECCOUNT(AL1); i++) {
            A.GOTO(AL0,i);
            if ((boolean) A.GETVAL(AL0+".BIT_SELE")) {
               String year=A.GETVALSQL(AL0+".YEARF");                
               String week=A.GETVALSQL(AL0+".WEEKF");                
               String art=A.GETVALSQL(AL0+".ART");                
               
            V.SELE = "" ;
            V.SELE=V.SELE+"BEGIN "+"\n";
            V.SELE=V.SELE+" UPDATE S_PR_ZAKAZ SET KPLOT="+kplot+"  WHERE YEAR="+year+" AND WW="+week+" AND ART="+art+"  ;"+"\n";
            V.SELE=V.SELE+"END; ";
          
            if (P.SQLEXECUT(V.SELE)!=true){ return ;}
            }
            }
            QUERY(G[0]);
            G[0].SETFOCUS();            
       }
       if ("B1".equals(name)) {//ИЗМЕНИТЬ  ПО заказам
            String kplot=P.P_SQL(GETF("KPLOT").getText(),V.TYPE_CHAR);    
            if ( FF.EMPTY(kplot)) {
                P.MESSERR("Не введен код участка");
                return;
            }
            for (int i = 1; i <= A.RECCOUNT(AL1); i++) {
            A.GOTO(AL1,i);
            if ((boolean) A.GETVAL(AL1+".BIT_SELE")) {
               String zakaz=A.GETVALSQL(AL1+".ZAKAZ");                
               
            V.SELE = "" ;
            V.SELE=V.SELE+"BEGIN "+"\n";
            V.SELE=V.SELE+" UPDATE S_PR_ZAKAZ SET KPLOT="+kplot+"  WHERE ZAKAZ="+zakaz+"  ;"+"\n";
            V.SELE=V.SELE+"END; ";
          
            if (P.SQLEXECUT(V.SELE)!=true){ return ;}
            }
            }
            QUERY(G[0]);
            G[0].SETFOCUS();            
       }
           
       
}

    @Override
    public void DBLCLICK_ALL(String name) {
        P.prn(name);
    if (name.equals("KPLOT")) { //
//        VM.DBLCLICK_ALL(THISFORM, name);
    }
    
    }
    
    @Override
    public boolean VALID_ALL(String name) {
        return true;
    }
    @Override
    public void DESTROY() {
        VALIDON=false;        
        A.CLOSE(AL1);
        A.CLOSE(AL0);
        P.SAVETOMEM(FILEMEM,new String[]{GETF("DATED").getText()});
        super.DESTROY(); //To change body of generated methods, choose Tools | Templates.
    }
    
    
}
   
/*
SELECT A.* FROM D_MOV1 A WHERE A.KWP=1001 
AND  SCAN IN (SELECT SCAN FROM D_MOV1 WHERE KWP!=1001 AND DATE_S>A.DATE_S)
AND DATE_S>=(SELECT MAX(DATEN) FROM CONFIG)
order by DATE_S

SELECT KWP,DATED1,COUNT(*) AS KOL FROM (
SELECT A.*,TRUNC(A.DATE_S,'HH24') AS DATED1 FROM D_MOV1 A WHERE A.KWP!=1001 AND A.DATE_S>=(SELECT MAX(DATEN) FROM CONFIG)
AND  SCAN IN (SELECT SCAN FROM D_MOV1 WHERE KWP=1001 AND DATE_S<A.DATE_S)
) 
GROUP BY KWP,DATED1
ORDER BY DATED1,KWP

SELECT * FROM D_MOV1 WHERE SCAN='00000000199159' ORDER BY DATE_S  -- ОДНОВРЕМЕННО СОСЧИТАЛИ В РАЗНЫХ МЕСТАХ

    */