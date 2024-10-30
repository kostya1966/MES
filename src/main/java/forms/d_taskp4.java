package forms;
import elements.Formr;
import elements.Gridr;
import prg.A;
import prg.P;
import prg.V;

public class d_taskp4 extends Formr {
    private final String AL1="d_taskp_run_full";
    private final int taskp=A.GETVALN(AL1,"taskp");
    private final String AL2="d_taskp4"+taskp;

    public d_taskp4() {
        super("d_taskp4","Список операций по заданию ",-100,-200);
        setTitle(getTitle()+" по заданию:"+taskp);
        setName(getName()+taskp);
    }

    @Override
    public void LOAD_OBJ() { //вызывается из конструктора
        //P.WRITE_INFO("Сообщение в инфопанели");
        B[32] = P.addobjB(this, "B32", "Выбрать текущее значение", "Занести значение текущей записи в поле ввода"); //добавляем кнопку выбора текущей записи и закрытия формы
        B[32].setVisible(SPR); // если не справочник-выбора занчит не из поля ввода , значит невидимая
        B[0] =P.addobjB(this, "B0", "Завершить операцию ", "Принудительное завершение операции");
        B[1] =P.addobjB(this, "B1", "Кнопка 2", "Описание работы кнопки 2");
        G[0] =P.addobjG(this,AL2,1,1,880, 500);
        B[0].setVisible(false); // при создании кода программно
        B[1].setVisible(false); // при создании кода программно
    }

    @Override
    public  void TABLEPROP(Gridr GRID) {//Свойства грида выполняется в P.addobjG
        GRID.VIEWRECNO=0; //не показывать номер записи в первой колонке -0
        GRID.RESTORECOL=1;//не восстанавливать размеры -0
        GRID.ALIAS = GRID.getName();     //когда ИМЯ ГРИДА И АЛИАС СОВПАДАЮТ
//   GRID.FREAD="d_taskp4_K";//форма корректуры по умолчанию пустая
//   GRID.TABLE="Gpartner..s_proper" ; // обращение к таблице при update insert delete по умолчанию равно GRID.ALIAS
        GRID.ENABLE_DEPLOY = false;  //вызов другой формы спецификации false - по умолчанию
        GRID.QUERY_MESS=true;  //сообщение при загрузке данных (true - есть по умолчанию)
        GRID.ENABLE_REFRESH=false;  //кнопка автообновления данных (false-запрещена по умолчанию)
        GRID.QUERYONLOAD=false;    //перегружать данные при запуске формы , даже если алиас существует false - по умолчанию
        GRID.HEADERH=80;

    }
    @Override
    public  void PREV_INITCOLUMN(Gridr GRID) {//Формирование массива для таблицы шапки и колонок , если несколько то по имени таблицы
        V.CAPTION= new String[]{"Номер по порядку","Код операции","Название операции","Тип операции","Название типа операции","Время начала операции","Время завершения операции","Статус выполнения","Ид. оборудования отправителя для транспортной операции","Ид. оборудования получателя для транспортной операции","Идентификатор типа тележки для транспорной операции","Признак выполнения сразу после подтверждения","Признак предварительной подгонки","Код типа оборудования отправления","Код типа оборудования получения","Название типа оборудования отправления","Название типа оборудования получения","Текст json задания","Время выбора операции для запуска","Количество деталей на операции","При отправлении 1- загрузка 2 - выгрузка","При доставке 1- загрузка 2 - выгрузка","Номер статуса оборудования отправителя","Название статуса оборудования отправителя","Номер статуса оборудования получателя","Название статуса оборудования получателя","Номер задания","Идентификатор записи","Кол-во тележек","Тип ячейки пакета выполнения","Код ячейки пакета выполнения","Номер пакета  выполнения операций на ячейке","Номер задания на ячейке для отладки","Номер пакета  сообщений"};
        V.FIELD= new String[]{"npp","code_op","name_op","id_type_op","name_type_op","time1","time2","status_run_name","eq_source","eq_target","id_type_truck","pr_force_done","status_prev","eq_type_source","eq_type_target","eq_ntype_source","eq_ntype_target","json","time0","count_det","op_from","op_to","state_id_source","state_name_source","state_id_target","state_name_target","taskp","id_taskp4","track_count","eq_type_real","eq_real","eq_lot","taskp_own","task_id"};
        V.FSIZE= new int[]{59,61,240,48,144,131,133,48,60,60,44,100,100,52,53,178,154,249,100,84,100,100,100,100,100,100,100,100,100,100,100,100,100,100};
    }

    @Override
    public  String PREV_QUERY(Gridr GRID) {//Формирование строки запроса
        V.SELE="SELECT *  FROM d_taskp4_v WHERE taskp="+taskp+" ORDER BY npp";
        return V.SELE;
    }

    @Override
    public String PREV_QUERY_REC(Gridr GRID) {// для таблиц получение запроса для одиночной записи
        V.SELE = "SELECT *  FROM d_taskp4 WHERE id_taskp4=" +A.GETVALSQL(AL2+".id_taskp4");// для вызова при редактировании
        return V.SELE;
    }

    @Override
    public void LOC_ABOUT() {//Расположение объектов относительно друг друга
        if (G[0].SCROLL!=null) {
            G[0].SCROLL.setBounds(1, 1, this.getWidth()-20, this.getHeight()-80);
        }
        locate(B[0],null,V.LOC_LEFT,0,G[0].SCROLL,V.LOC_DOWN,0) ;
        locate(B[1],B[0],V.LOC_RIGHT,0,G[0].SCROLL,V.LOC_DOWN,0) ;
        locate(B[32],B[1],V.LOC_RIGHT,0,G[0].SCROLL,V.LOC_DOWN,0) ;
    }

    @Override
    public void OPEN(){
        G[0].SETFOCUS();
    }

    @Override
    public boolean ISEDIT(Gridr GRID, int col) {//Разрешение на корректуру колонки
        if (GRID.FIELD[col-1].contains("BIT_")   ) {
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
        }
        if ("B32".equals(name)) {//Для кнопки B32 при вызове как справочник для выбора значений
            V.PARAMOT = new String[]{"OK"};
            THISFORM.DESTROY();
        }
    }



}//окнчание класса
