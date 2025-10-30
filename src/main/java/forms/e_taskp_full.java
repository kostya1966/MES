package forms;

import elements.Formr;
import elements.Gridr;
import prg.*;

import java.awt.*;

public class e_taskp_full extends Formr {
 private final String AL1="d_taskp_run_full";
public e_taskp_full() {
    super("e_taskp_full","Текущее выполнение заданий по тех. операциям",400,200);
}
    
    @Override
    public void LOAD_OBJ() { //вызывается из конструктора
    //P.WRITE_INFO("Сообщение в инфопанели");        
        B[32] = P.addobjB(this, "B32", "Выбрать текущее значение", "Занести значение текущей записи в поле ввода"); //добавляем кнопку выбора текущей записи и закрытия формы
        B[32].setVisible(SPR); // если не справочник-выбора занчит не из поля ввода , значит невидимая
//     B[0] =P.addobjB(this, "B0", "Распределить", "Ручное предварительное распределение заданий и бронирование оборудования"); 
     B[0] =P.addobjB(this, "B0", "По тех.операциям задания", "Просмотре статусов операций по текущему заданию"); 
     B[1] =P.addobjB(this, "B1", "Сервисные функции", "Дополнительные функции управления оборудованием"); 
     B[2] =P.addobjB(this, "B2", "Функции по операциям", "Выбор операции, выбор и проведение действий по обработке текущей операции");
     B[3] =P.addobjB(this, "B3", "Завершить операцию", "Программно завершить текущую операцию для текущего  задания");
     B[3].setVisible(false);
     B[4] =P.addobjB(this, "B4", "Исключить  задание", "Программно завершить выполнение текущего задания (статус ошибка 13)");
     B[5] =P.addobjB(this, "B5", "Перезапустить задание", "Инициализация задания для нового запуска (статус 0)");
     B[6] =P.addobjB(this, "B6", "ЛОГ выполнения", "Просмотр лога выполнения ткущего задания на текущий момент времени");

        CH[0] = P.addobjCH(this, "CH0", "Текущие");     //
        CH[0].SETVALUE(true);
        CH[1] = P.addobjCH(this, "CH1", "Фильтр");     //
        CH[2] = P.addobjCH(this, "CH2", "Сегодня");     //

     G[0] =P.addobjG(this,AL1,1,1,880, 500); 
     B[0].setEnabled(V.USER_ADMIN>=3 || P.VALID_MENUD("102"));
     B[2].setEnabled(V.USER_ADMIN>=3 || P.VALID_MENUD("102"));
     B[3].setEnabled(V.USER_ADMIN>=3 || P.VALID_MENUD("102"));
     B[4].setEnabled(V.USER_ADMIN>=3 || P.VALID_MENUD("102"));
     B[5].setEnabled(V.USER_ADMIN>=3 || P.VALID_MENUD("102"));
     
    }
    
   @Override
    public  void TABLEPROP(Gridr GRID) {//Свойства грида выполняется в P.addobjG
     GRID.VIEWRECNO=0; //не показывать номер записи в первой колонке -0
     GRID.RESTORECOL=1;//не восстанавливать размеры -0 
     GRID.ALIAS = GRID.getName();     //ИМЯ ГРИДА И АЛИАС СОВПАДАЮТ 
//   GRID.FREAD="d_taskp3gr_v_K";//форма корректуры
     GRID.ENABLE_DEPLOY = true;  //вызов другой формы спецификации
     GRID.HEADERH=70;
     GRID.ENABLE_REFRESH=true; //разрешено включить автообновление
     GRID.QUERY_MESS=false;
    }
   @Override
    public  void PREV_INITCOLUMN(Gridr GRID) {//Формирование массива для таблицы шапки и колонок , если несколько то по имени таблицы
       V.CAPTION= new String[]{"ШК","Номер задания ПФ","Статус выполнения","Название операций","Время начала задания","Время выполнения задания","Деталей на задании","Код тех. операции","Время тех. операции","Код лог.","Время лог. операции","Ид. ячейки отправителя","Ид. ячейки получателя","Код типа операции","Стаутус ТО предварительной","Автостарт для отладки","Кол-во выполнений для отладки","Фильтр","Стсатус текущего задания","Название типа операции"};
       V.FIELD= new String[]{"scan","taskp","status_run_name_full","name_op_full","time1","time_run","count_det","code_op","time_run_op","code_op_tr","time_run_op_tr","eq_source","eq_target","id_type_op","status_run_tr","auto_start","count_run","filter","status_run","name_type_op"};
       V.FSIZE= new int[]{60,56,147,440,124,78,50,62,70,60,67,58,57,49,60,80,80,60,51,131};
    }
    
   @Override
    public  String PREV_QUERY(Gridr GRID) {//Формирование строки запроса
     String WHERE="";
    if (CH[0].GETVALUE()) { //если включили только рабочие
        WHERE = WHERE + " AND ((status_run<9 AND status_run_tr<9) OR ((status_run=13 OR status_run_tr=13)" +
                " OR date_part('epoch'::text, now()-date_s)/3600<24))";
    }
       if (CH[1].GETVALUE()) { //если включили только рабочие
           WHERE = WHERE + " AND (filter=0)";
       }
       if (CH[2].GETVALUE()) { //если включили только СЕГОДНЯШНИЕ
           WHERE = WHERE + " AND (CURRENT_DATE::date=time1::date OR CURRENT_DATE::date=date_s::date)";
       }

    if (!WHERE.isEmpty()) {
        WHERE=" WHERE "+WHERE.substring(5);
    }
    V.SELE="SELECT A.*,get_name_op_taskp(taskp) as name_op_full,get_status_run_name_taskp(taskp) as status_run_name_full " +
            " FROM d_taskp1_v A"+WHERE+"  order by date_s desc LIMIT 300"; //для  законченных
    return V.SELE;
  }

   @Override
    public boolean QUERY(Gridr GRID) {//Формирование строки запроса
      V.TF=super.QUERY(GRID);  
      if (!V.TF){ return false;} 
      /*
      V.SELE="SELECT *  FROM d_taskp1_v WHERE status_run=7  order by taskp desc "; //для ожидающих транспортных для ручного перемещения
      if (P.SQLEXECT(V.SELE, "UD", false)==null || A.RECCOUNT("UD")==0)  {return V.TF;}
             if (P.MESSYESNO("Завершить операцию перемещения от "+A.GETVALS("UD.eq_source")+" к "+A.GETVALS("UD.eq_target")+" по заданию "+A.GETVALS("UD.taskp")+" ?")!=0) {
              return V.TF;
             }
             if (P.MESSYESNO("Вы уверены что кожа находится на "+A.GETVALS("UD.eq_target")+" по заданию "+A.GETVALS("UD.taskp")+" ?")!=0) {
              return V.TF;
             }
             
*/
      return V.TF;  
    }
    
   @Override
    public String PREV_QUERY_REC(Gridr GRID) {// для таблиц получение запроса для одиночной записи
        V.SELE = "SELECT *  FROM d_taskp1_v WHERE taskp=" +A.GETVALSQL(AL1+".taskp");// для вызова при редактировании
        return V.SELE;  
    }
    
    @Override
    public void LOC_ABOUT() {//Расположение объектов относительно друг друга
      if (G[0].SCROLL!=null) {
            G[0].SCROLL.setBounds(1, 1, this.getWidth()-20, this.getHeight()-80);
        }        
     locate(B[0],null,V.LOC_LEFT,0,G[0].SCROLL,V.LOC_DOWN,0) ;  
     locate(B[1],B[0],V.LOC_RIGHT,0,G[0].SCROLL,V.LOC_DOWN,0) ;  
     locate(B[2],B[1],V.LOC_RIGHT,0,G[0].SCROLL,V.LOC_DOWN,0) ;  
     locate(B[3],B[2],V.LOC_RIGHT,0,G[0].SCROLL,V.LOC_DOWN,0) ;  
     locate(B[4],B[3],V.LOC_RIGHT,0,G[0].SCROLL,V.LOC_DOWN,0) ;  
     locate(B[5],B[4],V.LOC_RIGHT,0,G[0].SCROLL,V.LOC_DOWN,0) ;  
     locate(CH[0],B[5],V.LOC_RIGHT,0,G[0].SCROLL,V.LOC_DOWN,0) ;
     locate(B[6],CH[0],V.LOC_RIGHT,0,G[0].SCROLL,V.LOC_DOWN,0) ;
     locate(CH[1],B[6],V.LOC_RIGHT,0,G[0].SCROLL,V.LOC_DOWN,0) ;
     locate(CH[2],CH[1],V.LOC_RIGHT,0,G[0].SCROLL,V.LOC_DOWN,0) ;

    }
    
  @Override    
  public void OPEN(){
  G[0].SETFOCUS();
  }
    
    @Override
    public boolean ISEDIT(Gridr GRID, int col) {//Разрешение на корректуру колонки
             if (GRID.FIELD[col-1].contains("BIT_")   ) {
                return false;
            }        return super.ISEDIT(GRID, col); //по умолчанию запроещено false
    }
      @Override
     public void CHANGERECNO(Gridr GRID,int row,int rec)   {//выполняется при изменении записи в гриде
     }
    
   @Override
    public void CLICK_ALL(String name) {//нажатие мышки на объекты формы
         if ("B9".equals(name)) {//Для кнопки BO
             P.SQLEXECT("select taskp_run("+VMES.idConfig+")", "UD");
             QUERY(G[0]);
           }
       //лог по заданию
       if ("B6".equals(name)) {
           //V.PARAMTO[0]=A.GETVALS(AL1+".taskp");
           P.CLOSEFORM("log_taskp");
           A.CLOSE("log_taskp");
           P.DOFORM("log_taskp",new String[]{A.GETVALS(AL1+".taskp")});
/*
           String taskp=A.GETVALS(AL1+".taskp");
           String AL="UD_"+taskp;
           V.SELE = "";
           V.SELE = "SELECT A.*  FROM log_taskp A WHERE A.taskp="+taskp+" AND vid>2 ORDER BY id DESC" ;
           FF._CLIPTEXT(V.SELE);
           P.SQLEXECT(V.SELE, AL);
           boolean tf=P.DOVIEW(AL, "ЛОГ ВЫПОЛНЕНИЯ ПО ЗАДАНИЮ "+taskp
                   ,"Ид. записи","Код ТО","Название тех. операции","Отправитель","Получатель - исполнитель","Описание действия","Время  действия","Номер таска"
                   ,"id","code_op","name_op","eq_source","eq_target","text","time_run","task_id"
                   ,60,50,250,70,70,250,125,60);
           A.CLOSE(AL);
*/
           return;
       }
       if ("B0new".equals(name)) {//по операциям
           DEPLOY(AL1);
       }
    //показать по операциям
         if ("B0".equals(name)) {
             String  WHERE ="";
             WHERE =WHERE +" A.taskp="+A.GETVALSQL(AL1+".taskp") ;
             String AL="UD_TASK_OP";
             V.SELE = "";
             V.SELE = "SELECT A.* \n" ;
             V.SELE=V.SELE+"FROM d_taskp4_v A"+"\n";
             V.SELE=V.SELE+"WHERE  "+WHERE+"  \n";             
             V.SELE=V.SELE+"ORDER BY npp,code_op "+"\n";             
        // FF._CLIPTEXT(V.SELE);
         P.SQLEXECT(V.SELE, AL);
                boolean tf=P.DOVIEW(AL, " ДАННЫЕ ПО ЗАДАНИЮ "+A.GETVALS(AL1+".taskp")
                        ,"№ п.п.","Код операции","Название операции","Тип операции","Кол-во деталей","Время начала","Время окончания","Время выполнения","Ид. ячейки отправителя","Ид. ячейки получателя","Статус","Номер  статуса отправителя","Название  статуса отправителя","Номер  статуса получателя","Название  статуса получателя"
                        ,"npp","code_op","name_op","name_type_op","count_det","time1","time2","time_run","eq_source","eq_target","status_run_name","state_id_source","state_name_source","state_id_target","state_name_target"
                        ,30,70,463,93,52,133,134,50,50,50,120,50,120,50,120);
            return;
        }
          String url=A.GETVALS("CONFIG.http_host")+":"+A.GETVALS("CONFIG.port_http")+"/MES_R?" ;
          String taskp=  A.GETVALS(AL1+".taskp");
//сервисные функции
       if ("B1".equals(name)) {
         int opm=  P.MENU(new String[]{"<>Переставить тележку", "<>Закрытие всех заданий для тележек"
                 ,"Изменить автозапуск","Обнулить счетчик выполнений заданий","Изменить фильтр","Задание в паузу","Снять паузу"}, B[1], new Font("Arial", 1, 16));
           if (opm==0) {
               return ;
           }
             url=A.GETVALS("CONFIG.http_host")+":"+A.GETVALS("CONFIG.port_http")+"/BACK?" ;
             String in="code=S"+opm+"&taskp="+taskp;
             String out=P.WEB_GET(url+in,"",""); //http://172.31.1.90:8001/BACK?code=043&taskp=4
             P.MESS(out); ;
             //QUERY_REC(G[0]);
              QUERY(G[0]);
             G[0].SETFOCUS();
             return;
           }

          String code_op=  A.GETVALS(AL1+".code_op");
          String code_op_tr=  A.GETVALS(AL1+".code_op_tr");
          int id_type_op=  A.GETVALN(AL1+".id_type_op"); 
          int id_type_op_tr=  A.GETVALN("CONFIG.id_type_op_tr"); 
          int idconfig=  A.GETVALN("CONFIG.id"); 
          int id_taskp4=  A.GETVALN(AL1+".id_taskp4"); 
          int id_taskp4_tr=  A.GETVALN(AL1+".id_taskp4_tr"); 
         //Операции над операциями
         if ("B2".equals(name)) {//
             String[] mopm=new String[]{"Перезапустить операцию", "Завершить операцию","Продолжить операцию"};
             int opm=  P.MENU(mopm, B[2], new Font("Arial", 1, 16));
             if (opm==0) {
                 return ;
             }
             String  WHERE ="";
             String in="";
             if (opm==1||opm==3) { // перезапустить операцыию
                 WHERE =WHERE +" A.taskp="+A.GETVALSQL(AL1+".taskp") ;
             }
             if (opm==2) { // перезапустить операцыию
                 WHERE =WHERE +" A.taskp="+A.GETVALSQL(AL1+".taskp") +" AND not time1 is null AND (time2 is null or status_run=13)";
             }

             String AL="UD_TASK_OP";
             V.SELE = "";
             V.SELE = "SELECT A.* \n" ;
             V.SELE=V.SELE+"FROM d_taskp4_v A"+"\n";
             V.SELE=V.SELE+"WHERE  "+WHERE+"  \n";
             V.SELE=V.SELE+"ORDER BY npp,code_op "+"\n";
             // FF._CLIPTEXT(V.SELE);
             P.SQLEXECT(V.SELE, AL);
             boolean tf=P.DOVIEW(AL, mopm[opm-1]+" ВЫБЕРИТЕ ОПЕРАЦИЮ.ЗАДАНИЕ "+A.GETVALS(AL1+".taskp")
                     ,"№ п.п.","Код операции","Название операции","Тип операции","Кол-во деталей","Время начала","Время окончания","Время выполнения","Ид. ячейки отправителя","Ид. ячейки получателя","Статус","Номер  статуса отправителя","Название  статуса отправителя","Номер  статуса получателя","Название  статуса получателя","Ид. записи"
                     ,"npp","code_op","name_op","name_type_op","count_det","time1","time2","time_run","eq_source","eq_target","status_run_name","state_id_source","state_name_source","state_id_target","state_name_target","id_taskp4"
                     ,30,70,463,93,52,133,134,50,50,50,120,50,120,50,120,60);
             if ((V.PARAMOT == null || V.PARAMOT[0].equals("F"))) {
                 return;
             }
             code_op=  A.GETVALS(AL+".code_op");
             id_type_op=  A.GETVALN(AL+".id_type_op");
             id_taskp4=  A.GETVALN(AL+".id_taskp4");
             url=A.GETVALS("CONFIG.http_host")+":"+A.GETVALS("CONFIG.port_http")+"/" ;
             if (opm==1) { // перезапустить операцыию
                 in="BACK?code=045&id_taskp4="+id_taskp4;
             }
             if (opm==2) { // завевршить
                 in="BACK?code=046&id_taskp4="+id_taskp4;
             }
             if (opm==3) { // продолжить операцыию
                 in="kafka?code=R01&id_taskp4="+id_taskp4;
             }
              String out=P.WEB_GET(url+in,"",""); //http://172.31.1.90:8001/BACK?code=045&id_taskp4=4   закрытие  оапераппции
             P.MESS(out);
             QUERY(G[0]);
            G[0].SETFOCUS();  
            return;
           }
         if ("B3".equals(name)) {//ЗАКРЫТИЕ ОПЕРАЦИИ
             String  WHERE ="";
             WHERE =WHERE +" A.taskp="+A.GETVALSQL(AL1+".taskp") +" AND not time1 is null AND (time2 is null or status_run=13)";
             String AL="UD_TASK_OP";
             V.SELE = "";
             V.SELE = "SELECT A.* \n" ;
             V.SELE=V.SELE+"FROM d_taskp4_v A"+"\n";
             V.SELE=V.SELE+"WHERE  "+WHERE+"  \n";
             V.SELE=V.SELE+"ORDER BY npp,code_op "+"\n";
             // FF._CLIPTEXT(V.SELE);
             P.SQLEXECT(V.SELE, AL);
             boolean tf=P.DOVIEW(AL, " ДАННЫЕ ПО ЗАДАНИЮ "+A.GETVALS(AL1+".taskp")
                     ,"№ п.п.","Код операции","Название операции","Тип операции","Кол-во деталей","Время начала","Время окончания","Время выполнения","Ид. ячейки отправителя","Ид. ячейки получателя","Статус","Номер  статуса отправителя","Название  статуса отправителя","Номер  статуса получателя","Название  статуса получателя"
                     ,"npp","code_op","name_op","name_type_op","count_det","time1","time2","time_run","eq_source","eq_target","status_run_name","state_id_source","state_name_source","state_id_target","state_name_target"
                     ,30,70,463,93,52,133,134,50,50,50,120,50,120,50,120);
             if ((V.PARAMOT == null || V.PARAMOT[0].equals("F"))) {
                 return;
             }
              code_op=  A.GETVALS(AL+".code_op");
              id_type_op=  A.GETVALN(AL+".id_type_op");
              id_taskp4=  A.GETVALN(AL+".id_taskp4");

             url=A.GETVALS("CONFIG.http_host")+":"+A.GETVALS("CONFIG.port_http")+"/BACK?" ;
             String in="code=046&id_taskp4="+id_taskp4;
             String out=P.WEB_GET(url+in,"",""); //http://172.31.1.90:8001/BACK?code=046&id_taskp4=4   закрытие  оапераппции
           P.MESS(out); ;
           QUERY(G[0]);
           G[0].SETFOCUS();            
          
           }
         if ("B4".equals(name)) {//
          if (P.MESSYESNO("Исключить из обработки  задание "+taskp+" ? (поставить в ошибку 13))")!=0) {
              return ;
          }
           url=A.GETVALS("CONFIG.http_host")+":"+A.GETVALS("CONFIG.port_http")+"/BACK?" ;
           String in="code=041&taskp="+taskp;
           String out=P.WEB_GET(url+in,"",""); //http://172.31.1.90:8001/BACK?code=041&taskp=4
           P.MESS(out); ;
           QUERY(G[0]);
           G[0].SETFOCUS();
           }
         //Инициализировать  и перезапустить задание
         if ("B5".equals(name)) {
          if (P.MESSYESNO(" Инициализировать  и перезапустить задание "+taskp+" ?")!=0) {
              return ;
          }
             url=A.GETVALS("CONFIG.http_host")+":"+A.GETVALS("CONFIG.port_http")+"/BACK?" ;
             String in="code=042&taskp="+taskp;
           String out=P.WEB_GET(url+in,"","");  //http://172.31.1.90:8001/BACK?code=042&taskp=4
           P.MESS(out); ;
           QUERY(G[0]);
           G[0].SETFOCUS();            
          
           }


       if ("CH0".equals(name)||"CH1".equals(name)||"CH2".equals(name)) {//Включить выключить
            QUERY(G[0]);             
            G[0].SETFOCUS();            
        }
        
    }
    
    
    @Override
    public void DEPLOY(String name) { 
        String NAMEF="d_taskp4";
        P.CLOSEFORM(NAMEF); 
        A.CLOSE(NAMEF); 
        Formr form=P.DOFORM(NAMEF); 
        form.PARENTFORM=this; 
    }    // для дочерних объектов на РАЗВЕРНУТЬ ИЗ ТУЛБАРА ДЛЯ ГРИДА 


    //изменение цвета в зависимости от условия
    @Override
    public Color DYNAMIC_CELL(Gridr grid, Component cell, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
      String name=grid.FIELD[column - 1];
        if ((grid.getName().equals(AL1)  && ( name.equals("status_run_tr_name")
                || name.equals("status_run_name")
                || name.equals("taskp")
                || name.equals("time_run_op")
                || name.equals("time_run_op_tr")
                || name.equals("name_op_full")
        )) ){ //по статусам
            int status_run = A.GETVALN( AL1 + ".status_run", row + 1);
            int status_run_tr = A.GETVALN( AL1 + ".status_run_tr", row + 1);
            double time_run_op_sec = A.GETVALD( AL1 + ".time_run_op_sec", row + 1);
            double time_run_op_tr_sec = A.GETVALD( AL1 + ".time_run_op_tr_sec", row + 1);

            Color color = new Color(255, 255, 255);
            if ((name.equals("status_run_name") && status_run==13) || (name.equals("status_run_tr_name") && status_run_tr==13)
                    || (name.equals("taskp") && (status_run_tr==13 || status_run==13))
                    || (name.equals("time_run_op_tr") && time_run_op_tr_sec>900)
                    || (name.equals("time_run_op") && time_run_op_sec>900)
            ) {
                color = new Color(255, 0, 0);
            }
            if ((name.equals("status_run_name") && status_run==4)
                    || (name.equals("status_run_tr_name") && status_run_tr==4)
                    || (name.equals("taskp") && (status_run_tr==4 || status_run==4)
            )) {
                color = new Color(0, 255, 0); // желтый
            }

            if ((name.equals("status_run_name") && status_run==0)
                    || (name.equals("status_run_tr_name") && status_run_tr==0)
                    || (name.equals("taskp") && status_run_tr==0 && status_run==0)
                    || (name.equals("name_op_full") && status_run==0  && status_run_tr==0)
            ){
               color = new Color(255, 255, 0); // желтый
            }
            return color;
        }
        return null;
    }

    
     }//окнчание класса
