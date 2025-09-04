package forms;
import elements.Formr;
import elements.Gridr;
import prg.A;
import prg.FF;
import prg.P;
import prg.V;
/*
--select * from d_author_query_roles_v where id_query in (select id_query  from s_query sq where app='dispatcher_erp')
--delete from d_author_query_roles where id_query in (select id_query  from s_query sq where app='dispatcher_erp')
--delete from d_author_query_roles where id_role in (select id_role  from s_author_roles  sq where role='')
 */
public class d_author_query_roles_v extends Formr {
    private final String AL1="d_author_query_roles_v";
    public String role=V.PARAMTO==null||V.PARAMTO[0]==null?"":V.PARAMTO[0];

    public d_author_query_roles_v() {
        super("d_author_query_roles_v","Данные по доступу ролей к запросам по авторизации",1000,500);
    }

    @Override
    public void LOAD_OBJ() { //вызывается из конструктора
        //P.WRITE_INFO("Сообщение в инфопанели");
        B[32] = P.addobjB(this, "B32", "Выбрать текущее значение", "Занести значение текущей записи в поле ввода"); //добавляем кнопку выбора текущей записи и закрытия формы
        B[32].setVisible(SPR); // если не справочник-выбора занчит не из поля ввода , значит невидимая
        B[0] =P.addobjB(this, "B0", " ИЗМЕНИТЬ ДОСТУП ", "Изменение текущего доступа на противоположный");
        B[1] =P.addobjB(this, "B1", "ВЫБРАТЬ РОЛЬ", "Фильтрация по  выбранной роли");
        B[2] =P.addobjB(this, "B2", "ЛОГИРОВАНИЕ", "Изменение текущего признака логирования на противоположный");

        G[0] =P.addobjG(this,AL1,1,1,880, 500);
     //   B[0].setVisible(false); // при создании кода программно
        B[2].setVisible(false); // при создании кода программно
    }

    @Override
    public  void TABLEPROP(Gridr GRID) {//Свойства грида выполняется в P.addobjG
        GRID.VIEWRECNO=0; //не показывать номер записи в первой колонке -0
        GRID.RESTORECOL=1;//не восстанавливать размеры -0
        GRID.ALIAS = GRID.getName();     //когда ИМЯ ГРИДА И АЛИАС СОВПАДАЮТ
//   GRID.FREAD="d_author_query_roles_v_K";//форма корректуры по умолчанию пустая
//   GRID.TABLE="Gpartner..s_proper" ; // обращение к таблице при update insert delete по умолчанию равно GRID.ALIAS
        GRID.ENABLE_DEPLOY = false;  //вызов другой формы спецификации false - по умолчанию
        GRID.QUERY_MESS=true;  //сообщение при загрузке данных (true - есть по умолчанию)
        GRID.ENABLE_REFRESH=true;  //кнопка автообновления данных (false-запрещена по умолчанию)
        GRID.QUERYONLOAD=false;    //перегружать данные при запуске формы , даже если алиас существует false - по умолчанию
    }
    @Override
    public  void PREV_INITCOLUMN(Gridr GRID) {//Формирование массива для таблицы шапки и колонок , если несколько то по имени таблицы
        V.CAPTION= new String[]{"Доступ на  выполнение","Роль","Описание роли","Топик запроса","Код запроса","Описание запроса","Время последнгего обращения","Метод запроса","Приложение запроса","IP последнего обращения","Ид. записи","Ид. роли","IP последнего обращения к роли","Ид. запроса","Признак разрешения 0- запрещен 1 разрешен","IP последнего обращения запроса","Время ввода записи","ПК ввода записи","Пример запроса"};
        V.FIELD= new String[]{"run_access","role","descr_role","topic","code","descr_query","time_last","method","app","iprem","id","id_role","iprem_role","id_query","run","iprem_query","date_s","pc_s","example"};
        V.FSIZE= new int[]{77,180,264,63,64,448,126,57,100,100,72,66,100,76,100,96,127,148,250};
    }

    @Override
    public  String PREV_QUERY(Gridr GRID) {//Формирование строки запроса
        String SELE="";
        String WHERE="";
        if (!role.isEmpty()) { //если ФИЛЬРТ ПО  ЗАДАНИЮ
            WHERE = WHERE + " AND role='"+role+"'";
        }
//        if (CH[0].GETVALUE()) { //если включили без сообщений промежуточных
  //          WHERE = WHERE + " AND vid>2";
    //    }
        if (!WHERE.isEmpty()) {
            WHERE=" WHERE "+ FF.SUBSTR(WHERE,5);
        }
        V.SELE="SELECT *  FROM d_author_query_roles_v "+WHERE+" ORDER BY time_last desc";
        setTitle("Доступ по авторизации для роли "+(role.equals("")?" ПО ВСЕМ РОЛЯМ":"по РОЛИ:"+role));
        return V.SELE;
    }

    @Override
    public String PREV_QUERY_REC(Gridr GRID) {// для таблиц получение запроса для одиночной записи
        V.SELE = "SELECT *  FROM d_author_query_roles_v WHERE id=" +A.GETVALSQL(AL1+".id");// для вызова при редактировании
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
    }

    @Override
    public void OPEN(){
        G[0].SETFOCUS();
    }

    @Override
    public boolean ISEDIT(Gridr GRID, int col) {//Разрешение на корректуру колонки
        if (GRID.FIELD[col-1].contains("run_access")   ) {
            return false;
        }
        return super.ISEDIT(GRID, col); //по умолчанию запроещено false
    }
    @Override
    public void CHANGERECNO(Gridr GRID,int row,int rec)   {//выполняется при изменении записи в гриде
    }

    @Override
    public void CLICK_ALL(String name) {//нажатие мышки на объекты формы
        if ("B0".equals(name)) {//Для кнопки BO
            V.SELE = "" ;
            V.SELE=V.SELE+"UPDATE d_author_query_roles SET run=case when run=0 then 1 else 0 end WHERE id="+A.GETVALSQL(AL1+".id")+ ";\n";
            if (P.SQLEXECUT(V.SELE)!=true){ return ;}
            QUERY_REC(G[0]);
            G[0].SETFOCUS();

        }
        if ("B1".equals(name)) {//ыильтр на задание
            V.SELE = "" ;
            //V.SELE=V.SELE+"SELECT role||'('||descr_role||')' FROM d_author_query_roles_v GROUP BY role,descr_role  ORDER BY role DESC LIMIT 50 ;"+"\n";
            V.SELE=V.SELE+"SELECT role FROM d_author_query_roles_v GROUP BY role  ORDER BY role DESC ;"+"\n";
            //if (P.SQLEXECT(V.SELE,"UD")==null) { return ;}
            String[] strm1=P.FILL_ARRAY_FROM_QUERY(V.SELE);
            strm1[0]="ВСЕ РОЛИ";
            int BAR1 = P.MENU(strm1, null, new java.awt.Font("Arial", 1, 16));

            if (BAR1 == 0) {
                return;
            }
            if (BAR1 == 1) {
                role="";
            } else {
                role=strm1[BAR1-1];
            }
            // setTitle("Протокол обмена на выполнение тех.операций "+strm1[BAR1-1]);
            QUERY(G[0]);
            G[0].SETFOCUS();
        }
    }


    @Override
    public void DEPLOY(String name) {
        String NAMEF="d_author_query_roles_v";
        P.CLOSEFORM(NAMEF);
        A.CLOSE(NAMEF);
        Formr form=P.DOFORM(NAMEF);
        form.PARENTFORM=this;
    }    // для дочерних объектов на РАЗВЕРНУТЬ ИЗ ТУЛБАРА ДЛЯ ГРИДА

    public void CLICK_GRID(String name) {//нажатие мышки на КНОПКАХ ГРИДА
        P.MESS("ПРОВЕРКА");
    }


}//окнчание класса
