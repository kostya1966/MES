package forms;

import elements.*;
import kafka.Kafka;
import prg.A;
import prg.FF;
import prg.P;
import prg.V;

public class d_taskp extends Formr {
    String AL = "d_taskp";
    String AL0 = AL+"0";
    String AL1 = AL+"1";
    String AL2 = AL+"2";
    String AL3 = AL+"3";
    String AL4 = AL+"4";
    
    String DATE_R = " ";
    public String FILEMEM=AL+".mem";
    public String WHERE1  = " A.DATED>=SYSDATE-30 ";
    public String WHERE2  = " NOT B.WEEKF IS NULL ";
    public String WHERE  = WHERE1;
    public boolean PRWHERE  = false;
    public Kafka BROKER;
    public String PUB=" "; // КУДА ПОСЫДАТЬ ЗАПРОСЫ 
    public String SUB="/system/mytopicMES_R999/";    //ПОДПИСКА ПОЛУЧЕНИЯ ОТВЕТОВ
    
    public d_taskp() {
        super("d_taskp", "Действующие задания обработки полуфабрикатов", 900, 400);
        ENABLE_PRINT = true;
    }

    @Override
    public void LOAD_OBJ() { //вызывается из конструктора
    String[] REST=  P.RESTOREMEM(FILEMEM, 1);        
      
        B[0] =P.addobjB(this, "B0", "Изменить по неделям", "Ввод нового кода участка  для выбранных недель"); 
        B[1] =P.addobjB(this, "B1", "Изменить по заказам", "Ввод новой даты запуска для выбранных заказов"); 
        
        G[0] = P.addobjG(this, AL0, 1, 1, 880, 500);  //
        G[1] = P.addobjG(this, AL1, 1, 1, 880, 500); //
        G[2] = P.addobjG(this, AL2, 1, 1, 880, 500); //
        G[3] = P.addobjG(this, AL3, 1, 1, 880, 500); //
        G[4] = P.addobjG(this, AL4, 1, 1, 880, 500); //
        
        
        B[0].setEnabled(V.USER_ADMIN>=3 || P.VALID_MENUD("117"));
        B[1].setEnabled(B[0].isEnabled());
        if (!FF.isDATE(REST[0])) {
            REST[0]=FF.DATES();
        }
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
       //GRID.SETLOCATEFOR("DATED");
      } 
        
    }

    @Override
    public void PREV_INITCOLUMN(Gridr GRID) {//Формирование массива для таблицы шапки и колонок , если несколько то по имени таблицы
        if (GRID.getName().equals(AL0)) {
         String C[]={"Номер задания ПФ","Время получения","Деталей","Ячейка раскладки","Конфигурация","Штрихкод","Время начала","Время окончания","Время выполнения"};
         String F[]={"taskp","date_s","count_det","eq_id","idconfig","scan","time1","time2","time_run"};
         int S[]={79,123,60,61,60,96,125,125,60};
            V.CAPTION = C;
            V.FIELD = F;
            V.FSIZE = S;
        }
        if (GRID.getName().equals(AL1)) {
         String C[]={"№ п.п.","Код операции","Название операции","Тип операции","Кол-во деталей","Время начала","Время окончания","Время выполнения","Ид. ячейки отправителя","Ид. ячейки получателя","Статус"};
         String F[]={"npp","code_op","name_op","name_type_op","count_det","time1","time2","time_run","eq_source","eq_target","status_run"};
         int S[]={30,70,305,93,52,133,134,60,50,50,87};
            V.CAPTION = C;
            V.FIELD = F;
            V.FSIZE = S;
        }
        
        if (GRID.getName().equals(AL2)) {
         String C[]={"Ид.","Номер задания плана","Артикул","Размер","Партия","Кол детали","Обозначение","Название","Полупара","Номер парника"};
         String F[]={"id","task","art","asize","part","detail_id","detail_code","detail_name","pair","number_pair"};
         int S[]={30,67,81,36,81,50,58,190,32,55};
            V.CAPTION = C;
            V.FIELD = F;
            V.FSIZE = S;
        }
        
        if (GRID.getName().equals(AL3)) {
         String C[]={"№ п.п.","Код операции","Название операции","Тип операции","Номер детали"};
         String F[]={"npp","code_op","name_op","name_type_op","detail_id"};
         int S[]={45,65,162,102,64};
            V.CAPTION = C;
            V.FIELD = F;
            V.FSIZE = S;
        }
        
        if (GRID.getName().equals(AL4)) {
         String C[]={"Куда","Ид. ячейки","Название ячейки","Статус","Название статуса","Время обновления"};
         String F[]={"wh","eq_id","eq_name","state_id","state_name","time_state"};
         int S[]={50,45,180,40,80,120};
            V.CAPTION = C;
            V.FIELD = F;
            V.FSIZE = S;
        }
        
    }

    
    @Override
    public String PREV_QUERY(Gridr GRID) {//Формирование строки запроса
        if (GRID.getName().equals(AL0)) {
            V.SELE = "SELECT A.* \n" +
                      "FROM d_taskp1_v A\n" +
                       " ORDER BY A.date_s DESC,A.taskp DESC LIMIT 3000";
        }
        if (GRID.getName().equals(AL1)) {
            WHERE ="";
            WHERE =WHERE +" A.taskp="+A.GETVALSQL(AL0+".taskp") ;
            V.SELE = "";
            V.SELE = "SELECT A.* \n" ;
             V.SELE=V.SELE+"FROM d_taskp4_v A"+"\n";
             V.SELE=V.SELE+"WHERE  "+WHERE+"  \n";             
             V.SELE=V.SELE+"ORDER BY npp,code_op "+"\n";             
        }
        if (GRID.getName().equals(AL2)) {
            WHERE ="";
            WHERE =WHERE +" A.taskp="+A.GETVALSQL(AL0+".taskp") ;
            
            V.SELE = "SELECT A.*\n" +
                      "FROM d_taskp2_v A\n" +
                      "WHERE  "+WHERE+"  \n"+             
                       "order by task,detail_code";
//          FF._CLIPTEXT(V.SELE);
        }
        if (GRID.getName().equals(AL3)) {
            WHERE ="";
//            WHERE =WHERE +" A.taskp="+A.GETVALSQL(AL0+".taskp")+" and A.code_op="+A.GETVALSQL(AL1+".code_op")+" and A.npp="+A.GETVALSQL(AL1+".npp") ;
            WHERE =WHERE +" A.taskp="+A.GETVALSQL(AL0+".taskp")+" and A.detail_id="+A.GETVALSQL(AL2+".detail_id") ;
            
          V.SELE = "";
            V.SELE = "SELECT A.* \n" ;
             V.SELE=V.SELE+"FROM d_taskp3 A"+"\n";
             V.SELE=V.SELE+"WHERE  "+WHERE+"  \n";             
             V.SELE=V.SELE+"ORDER BY npp,code_op "+"\n";             
        }
        if (GRID.getName().equals(AL4)) {
            WHERE ="";
            WHERE =WHERE +" A.taskp="+A.GETVALSQL(AL0+".taskp")+" and A.detail_id="+A.GETVALSQL(AL2+".detail_id") ;
            
          V.SELE = "";
            V.SELE = "SELECT a.*,'source' as wh from e_eq a  where a.eq_type="+A.GETVALSQL(AL1+".eq_type_source")+ "\n" ;
             V.SELE=V.SELE+" union all\n" ;
             V.SELE=V.SELE+"SELECT a.*,'target' as wh from e_eq a  where a.eq_type="+A.GETVALSQL(AL1+".eq_type_target")+ "\n" ;
             V.SELE=V.SELE+" ORDER BY wh ";             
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
  
        
       int y1=5;
        //задания
         if (G[0].SCROLL!=null) {
            G[0].SCROLL.setBounds(0, y1, this.getWidth()/20*5, this.getHeight()-y1-40);
         }
         //операции на задание
         int x1=G[0].SCROLL.getWidth()+1;
         if (G[1].SCROLL!=null) {
            G[1].SCROLL.setBounds(x1, y1, this.getWidth()/20*12-5, (this.getHeight()-y1)/10*6);
         } 
         //оборудование
         int x4=x1+G[1].SCROLL.getWidth()+1;
         if (G[4].SCROLL!=null) {
            G[4].SCROLL.setBounds(x4, y1, this.getWidth()/20*3-5, (this.getHeight()-y1)/10*6);
         } 
         
         //детали
         int y2=y1+G[1].SCROLL.getHeight();
         if (G[2].SCROLL!=null) {
            G[2].SCROLL.setBounds(x1, y2, (this.getWidth()-x1)/10*6-20, (this.getHeight()-y1)/10*4-40);
         }        
//операции на деталь
         int x2=x1+G[2].SCROLL.getWidth()+1;
         if (G[3].SCROLL!=null) {
            G[3].SCROLL.setBounds(x2, y2, (this.getWidth()-x1)/10*4-20, (this.getHeight()-y1)/10*4-40);
         }        
         
  LOCOBJR=G[0].SCROLL; LOCOBJD=G[1].SCROLL;int xy=10;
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
            QUERY(G[2]);
        }
        if (GRID.getName().equals(AL2)) {
             //     GETF("DATED").SETVALUE(A.GETVAL(AL0+".DATED"));
            QUERY(G[3]);
        }
        if (GRID.getName().equals(AL1)) {
            QUERY(G[4]);
        }

    }

    
      @Override
    public void CLICK_ALL(String name) {//нажатие мышки на объекты формы
        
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