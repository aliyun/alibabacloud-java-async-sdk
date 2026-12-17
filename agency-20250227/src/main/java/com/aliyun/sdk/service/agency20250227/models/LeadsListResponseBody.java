// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agency20250227.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link LeadsListResponseBody} extends {@link TeaModel}
 *
 * <p>LeadsListResponseBody</p>
 */
public class LeadsListResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AccessDeniedDetail")
    private String accessDeniedDetail;

    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("HttpStatusCode")
    private Integer httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("Msg")
    private String msg;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private LeadsListResponseBody(Builder builder) {
        this.accessDeniedDetail = builder.accessDeniedDetail;
        this.code = builder.code;
        this.data = builder.data;
        this.httpStatusCode = builder.httpStatusCode;
        this.message = builder.message;
        this.msg = builder.msg;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static LeadsListResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accessDeniedDetail
     */
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return httpStatusCode
     */
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return msg
     */
    public String getMsg() {
        return this.msg;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private String accessDeniedDetail; 
        private String code; 
        private Data data; 
        private Integer httpStatusCode; 
        private String message; 
        private String msg; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(LeadsListResponseBody model) {
            this.accessDeniedDetail = model.accessDeniedDetail;
            this.code = model.code;
            this.data = model.data;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.msg = model.msg;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The detailed information about access denial returned by the POP API when RAM permissions are insufficient.</p>
         * 
         * <strong>example:</strong>
         * <p>None</p>
         */
        public Builder accessDeniedDetail(String accessDeniedDetail) {
            this.accessDeniedDetail = accessDeniedDetail;
            return this;
        }

        /**
         * <p>The status code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The returned data.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The HTTP status code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The message.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The message, same as Message.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        public Builder msg(String msg) {
            this.msg = msg;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>01A1239A-7A52-5746-B35C-5A1AD304F2D7</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public LeadsListResponseBody build() {
            return new LeadsListResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link LeadsListResponseBody} extends {@link TeaModel}
     *
     * <p>LeadsListResponseBody</p>
     */
    public static class DataData extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AssignedEmpId")
        private String assignedEmpId;

        @com.aliyun.core.annotation.NameInMap("AssignedEmpName")
        private String assignedEmpName;

        @com.aliyun.core.annotation.NameInMap("BusinessRelationType")
        private Integer businessRelationType;

        @com.aliyun.core.annotation.NameInMap("CustomerName")
        private String customerName;

        @com.aliyun.core.annotation.NameInMap("GmtCreate")
        private Long gmtCreate;

        @com.aliyun.core.annotation.NameInMap("GmtLastOperate")
        private Long gmtLastOperate;

        @com.aliyun.core.annotation.NameInMap("GmtProtectionEnd")
        private Long gmtProtectionEnd;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("LeadsName")
        private String leadsName;

        @com.aliyun.core.annotation.NameInMap("LeadsStatus")
        private Integer leadsStatus;

        @com.aliyun.core.annotation.NameInMap("LeadsTag")
        private String leadsTag;

        @com.aliyun.core.annotation.NameInMap("LeadsType")
        private Integer leadsType;

        @com.aliyun.core.annotation.NameInMap("OperatorName")
        private String operatorName;

        @com.aliyun.core.annotation.NameInMap("RecommendReason")
        private String recommendReason;

        @com.aliyun.core.annotation.NameInMap("ReportCount")
        private Integer reportCount;

        @com.aliyun.core.annotation.NameInMap("ReportSuccessCount")
        private Integer reportSuccessCount;

        private DataData(Builder builder) {
            this.assignedEmpId = builder.assignedEmpId;
            this.assignedEmpName = builder.assignedEmpName;
            this.businessRelationType = builder.businessRelationType;
            this.customerName = builder.customerName;
            this.gmtCreate = builder.gmtCreate;
            this.gmtLastOperate = builder.gmtLastOperate;
            this.gmtProtectionEnd = builder.gmtProtectionEnd;
            this.id = builder.id;
            this.leadsName = builder.leadsName;
            this.leadsStatus = builder.leadsStatus;
            this.leadsTag = builder.leadsTag;
            this.leadsType = builder.leadsType;
            this.operatorName = builder.operatorName;
            this.recommendReason = builder.recommendReason;
            this.reportCount = builder.reportCount;
            this.reportSuccessCount = builder.reportSuccessCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DataData create() {
            return builder().build();
        }

        /**
         * @return assignedEmpId
         */
        public String getAssignedEmpId() {
            return this.assignedEmpId;
        }

        /**
         * @return assignedEmpName
         */
        public String getAssignedEmpName() {
            return this.assignedEmpName;
        }

        /**
         * @return businessRelationType
         */
        public Integer getBusinessRelationType() {
            return this.businessRelationType;
        }

        /**
         * @return customerName
         */
        public String getCustomerName() {
            return this.customerName;
        }

        /**
         * @return gmtCreate
         */
        public Long getGmtCreate() {
            return this.gmtCreate;
        }

        /**
         * @return gmtLastOperate
         */
        public Long getGmtLastOperate() {
            return this.gmtLastOperate;
        }

        /**
         * @return gmtProtectionEnd
         */
        public Long getGmtProtectionEnd() {
            return this.gmtProtectionEnd;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return leadsName
         */
        public String getLeadsName() {
            return this.leadsName;
        }

        /**
         * @return leadsStatus
         */
        public Integer getLeadsStatus() {
            return this.leadsStatus;
        }

        /**
         * @return leadsTag
         */
        public String getLeadsTag() {
            return this.leadsTag;
        }

        /**
         * @return leadsType
         */
        public Integer getLeadsType() {
            return this.leadsType;
        }

        /**
         * @return operatorName
         */
        public String getOperatorName() {
            return this.operatorName;
        }

        /**
         * @return recommendReason
         */
        public String getRecommendReason() {
            return this.recommendReason;
        }

        /**
         * @return reportCount
         */
        public Integer getReportCount() {
            return this.reportCount;
        }

        /**
         * @return reportSuccessCount
         */
        public Integer getReportSuccessCount() {
            return this.reportSuccessCount;
        }

        public static final class Builder {
            private String assignedEmpId; 
            private String assignedEmpName; 
            private Integer businessRelationType; 
            private String customerName; 
            private Long gmtCreate; 
            private Long gmtLastOperate; 
            private Long gmtProtectionEnd; 
            private Long id; 
            private String leadsName; 
            private Integer leadsStatus; 
            private String leadsTag; 
            private Integer leadsType; 
            private String operatorName; 
            private String recommendReason; 
            private Integer reportCount; 
            private Integer reportSuccessCount; 

            private Builder() {
            } 

            private Builder(DataData model) {
                this.assignedEmpId = model.assignedEmpId;
                this.assignedEmpName = model.assignedEmpName;
                this.businessRelationType = model.businessRelationType;
                this.customerName = model.customerName;
                this.gmtCreate = model.gmtCreate;
                this.gmtLastOperate = model.gmtLastOperate;
                this.gmtProtectionEnd = model.gmtProtectionEnd;
                this.id = model.id;
                this.leadsName = model.leadsName;
                this.leadsStatus = model.leadsStatus;
                this.leadsTag = model.leadsTag;
                this.leadsType = model.leadsType;
                this.operatorName = model.operatorName;
                this.recommendReason = model.recommendReason;
                this.reportCount = model.reportCount;
                this.reportSuccessCount = model.reportSuccessCount;
            } 

            /**
             * <p>The ID of the assigned employee.</p>
             * 
             * <strong>example:</strong>
             * <p>123231</p>
             */
            public Builder assignedEmpId(String assignedEmpId) {
                this.assignedEmpId = assignedEmpId;
                return this;
            }

            /**
             * <p>The name of the assigned employee.</p>
             * 
             * <strong>example:</strong>
             * <p>张三</p>
             */
            public Builder assignedEmpName(String assignedEmpName) {
                this.assignedEmpName = assignedEmpName;
                return this;
            }

            /**
             * <p>The account association type.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder businessRelationType(Integer businessRelationType) {
                this.businessRelationType = businessRelationType;
                return this;
            }

            /**
             * <p>The name of the customer.</p>
             * 
             * <strong>example:</strong>
             * <p>XXX科技有限公司</p>
             */
            public Builder customerName(String customerName) {
                this.customerName = customerName;
                return this;
            }

            /**
             * <p>The creation time. The value is a timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1556529050000</p>
             */
            public Builder gmtCreate(Long gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The last operation time. The value is a timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1556529050000</p>
             */
            public Builder gmtLastOperate(Long gmtLastOperate) {
                this.gmtLastOperate = gmtLastOperate;
                return this;
            }

            /**
             * <p>The protection period expiration time. The value is a timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1556529050000</p>
             */
            public Builder gmtProtectionEnd(Long gmtProtectionEnd) {
                this.gmtProtectionEnd = gmtProtectionEnd;
                return this;
            }

            /**
             * <p>The primary key ID of the lead.</p>
             * 
             * <strong>example:</strong>
             * <p>45</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The name of the lead.</p>
             * 
             * <strong>example:</strong>
             * <p>MaaS-近30天在百炼有较多调用次数-企业</p>
             */
            public Builder leadsName(String leadsName) {
                this.leadsName = leadsName;
                return this;
            }

            /**
             * <p>The lead status. Valid values: 1 = Pending, 2 = Following up, 3 = Not interested, 4 = Interested, 5 = Expired.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder leadsStatus(Integer leadsStatus) {
                this.leadsStatus = leadsStatus;
                return this;
            }

            /**
             * <p>The tag of the lead.</p>
             * 
             * <strong>example:</strong>
             * <p>maas</p>
             */
            public Builder leadsTag(String leadsTag) {
                this.leadsTag = leadsTag;
                return this;
            }

            /**
             * <p>The type of the lead.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder leadsType(Integer leadsType) {
                this.leadsType = leadsType;
                return this;
            }

            /**
             * <p>The name of the last operator.</p>
             * 
             * <strong>example:</strong>
             * <p>张三</p>
             */
            public Builder operatorName(String operatorName) {
                this.operatorName = operatorName;
                return this;
            }

            /**
             * <p>The reason for recommendation.</p>
             * 
             * <strong>example:</strong>
             * <p>客户为公海未关联企业，近30天有百炼平Qwen系列模型调用，请跟进客户MaaS相关需求</p>
             */
            public Builder recommendReason(String recommendReason) {
                this.recommendReason = recommendReason;
                return this;
            }

            /**
             * <p>The number of reports.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder reportCount(Integer reportCount) {
                this.reportCount = reportCount;
                return this;
            }

            /**
             * <p>The number of successful reports.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder reportSuccessCount(Integer reportSuccessCount) {
                this.reportSuccessCount = reportSuccessCount;
                return this;
            }

            public DataData build() {
                return new DataData(this);
            } 

        } 

    }
    /**
     * 
     * {@link LeadsListResponseBody} extends {@link TeaModel}
     *
     * <p>LeadsListResponseBody</p>
     */
    public static class PageInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Page")
        private Integer page;

        @com.aliyun.core.annotation.NameInMap("PageSize")
        private Integer pageSize;

        @com.aliyun.core.annotation.NameInMap("Total")
        private Integer total;

        private PageInfo(Builder builder) {
            this.page = builder.page;
            this.pageSize = builder.pageSize;
            this.total = builder.total;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PageInfo create() {
            return builder().build();
        }

        /**
         * @return page
         */
        public Integer getPage() {
            return this.page;
        }

        /**
         * @return pageSize
         */
        public Integer getPageSize() {
            return this.pageSize;
        }

        /**
         * @return total
         */
        public Integer getTotal() {
            return this.total;
        }

        public static final class Builder {
            private Integer page; 
            private Integer pageSize; 
            private Integer total; 

            private Builder() {
            } 

            private Builder(PageInfo model) {
                this.page = model.page;
                this.pageSize = model.pageSize;
                this.total = model.total;
            } 

            /**
             * <p>The current page number.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder page(Integer page) {
                this.page = page;
                return this;
            }

            /**
             * <p>The number of entries per page.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder pageSize(Integer pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            /**
             * <p>The total number of entries.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder total(Integer total) {
                this.total = total;
                return this;
            }

            public PageInfo build() {
                return new PageInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link LeadsListResponseBody} extends {@link TeaModel}
     *
     * <p>LeadsListResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AccessDeniedDetail")
        private String accessDeniedDetail;

        @com.aliyun.core.annotation.NameInMap("Code")
        private String code;

        @com.aliyun.core.annotation.NameInMap("Data")
        private java.util.List<DataData> data;

        @com.aliyun.core.annotation.NameInMap("HttpStatusCode")
        private Integer httpStatusCode;

        @com.aliyun.core.annotation.NameInMap("Message")
        private String message;

        @com.aliyun.core.annotation.NameInMap("Msg")
        private String msg;

        @com.aliyun.core.annotation.NameInMap("NextToken")
        private String nextToken;

        @com.aliyun.core.annotation.NameInMap("PageInfo")
        private PageInfo pageInfo;

        @com.aliyun.core.annotation.NameInMap("PageNo")
        private Integer pageNo;

        @com.aliyun.core.annotation.NameInMap("PageSize")
        private Integer pageSize;

        @com.aliyun.core.annotation.NameInMap("RequestId")
        private String requestId;

        @com.aliyun.core.annotation.NameInMap("Total")
        private Integer total;

        private Data(Builder builder) {
            this.accessDeniedDetail = builder.accessDeniedDetail;
            this.code = builder.code;
            this.data = builder.data;
            this.httpStatusCode = builder.httpStatusCode;
            this.message = builder.message;
            this.msg = builder.msg;
            this.nextToken = builder.nextToken;
            this.pageInfo = builder.pageInfo;
            this.pageNo = builder.pageNo;
            this.pageSize = builder.pageSize;
            this.requestId = builder.requestId;
            this.total = builder.total;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return accessDeniedDetail
         */
        public String getAccessDeniedDetail() {
            return this.accessDeniedDetail;
        }

        /**
         * @return code
         */
        public String getCode() {
            return this.code;
        }

        /**
         * @return data
         */
        public java.util.List<DataData> getData() {
            return this.data;
        }

        /**
         * @return httpStatusCode
         */
        public Integer getHttpStatusCode() {
            return this.httpStatusCode;
        }

        /**
         * @return message
         */
        public String getMessage() {
            return this.message;
        }

        /**
         * @return msg
         */
        public String getMsg() {
            return this.msg;
        }

        /**
         * @return nextToken
         */
        public String getNextToken() {
            return this.nextToken;
        }

        /**
         * @return pageInfo
         */
        public PageInfo getPageInfo() {
            return this.pageInfo;
        }

        /**
         * @return pageNo
         */
        public Integer getPageNo() {
            return this.pageNo;
        }

        /**
         * @return pageSize
         */
        public Integer getPageSize() {
            return this.pageSize;
        }

        /**
         * @return requestId
         */
        public String getRequestId() {
            return this.requestId;
        }

        /**
         * @return total
         */
        public Integer getTotal() {
            return this.total;
        }

        public static final class Builder {
            private String accessDeniedDetail; 
            private String code; 
            private java.util.List<DataData> data; 
            private Integer httpStatusCode; 
            private String message; 
            private String msg; 
            private String nextToken; 
            private PageInfo pageInfo; 
            private Integer pageNo; 
            private Integer pageSize; 
            private String requestId; 
            private Integer total; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.accessDeniedDetail = model.accessDeniedDetail;
                this.code = model.code;
                this.data = model.data;
                this.httpStatusCode = model.httpStatusCode;
                this.message = model.message;
                this.msg = model.msg;
                this.nextToken = model.nextToken;
                this.pageInfo = model.pageInfo;
                this.pageNo = model.pageNo;
                this.pageSize = model.pageSize;
                this.requestId = model.requestId;
                this.total = model.total;
            } 

            /**
             * <p>The detailed information about access denial returned by the POP API when RAM permissions are insufficient.</p>
             * 
             * <strong>example:</strong>
             * <p>None</p>
             */
            public Builder accessDeniedDetail(String accessDeniedDetail) {
                this.accessDeniedDetail = accessDeniedDetail;
                return this;
            }

            /**
             * <p>The status code.</p>
             * 
             * <strong>example:</strong>
             * <p>200</p>
             */
            public Builder code(String code) {
                this.code = code;
                return this;
            }

            /**
             * <p>The returned data.</p>
             * 
             * <strong>example:</strong>
             * <p>[]</p>
             */
            public Builder data(java.util.List<DataData> data) {
                this.data = data;
                return this;
            }

            /**
             * <p>The HTTP status code.</p>
             * 
             * <strong>example:</strong>
             * <p>200</p>
             */
            public Builder httpStatusCode(Integer httpStatusCode) {
                this.httpStatusCode = httpStatusCode;
                return this;
            }

            /**
             * <p>The message.</p>
             * 
             * <strong>example:</strong>
             * <p>SUCCESS</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            /**
             * <p>The message, same as Message.</p>
             * 
             * <strong>example:</strong>
             * <p>SUCCESS</p>
             */
            public Builder msg(String msg) {
                this.msg = msg;
                return this;
            }

            /**
             * <p>The next page cursor for cursor-based pagination. An empty value indicates that all data has been retrieved.</p>
             */
            public Builder nextToken(String nextToken) {
                this.nextToken = nextToken;
                return this;
            }

            /**
             * <p>The pagination information.</p>
             * 
             * <strong>example:</strong>
             * <p>{}</p>
             */
            public Builder pageInfo(PageInfo pageInfo) {
                this.pageInfo = pageInfo;
                return this;
            }

            /**
             * <p>The current page number.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder pageNo(Integer pageNo) {
                this.pageNo = pageNo;
                return this;
            }

            /**
             * <p>The number of entries per page.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder pageSize(Integer pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            /**
             * <p>The request ID.</p>
             * 
             * <strong>example:</strong>
             * <p>9C14ADFE-DF0A-54D4-8BD5-45D0839246B4</p>
             */
            public Builder requestId(String requestId) {
                this.requestId = requestId;
                return this;
            }

            /**
             * <p>The total number of entries.</p>
             * 
             * <strong>example:</strong>
             * <p>16</p>
             */
            public Builder total(Integer total) {
                this.total = total;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
