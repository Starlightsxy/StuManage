/**
 * 学生基本信息
 */
export interface StudentVIEW{
    stuNo: number;
    stuName: string;
    stuSex: number;
    stuAge: number;
    gradeName: string;
    className: string;

}

/**
 * 修改或添加的学生实体类
 */
export interface StuDataDTO{
    stuNo: number | null;
    stuName: string | null;
    stuAge: number | null;
    stuSex: number | undefined;
    gradeNo: number | null;
    classesNo: number | null;
}

export interface StuDataVO extends StuDataDTO {}