/**
 * 班级下拉框数据type
 */
export interface ClassSelVO {
    classesNo: number;
    className: string;
}

/**
 * 班级数据展示
 */
export interface ClassesVO {
   classesNo:number;
   className:string;
   gradeName:string;
   headTeacherName:string;
}