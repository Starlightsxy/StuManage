/**
 * 分页信息
 */
export interface page<T> {
    total: number; // 总记录数
    pageList: T; // 分页数据
}