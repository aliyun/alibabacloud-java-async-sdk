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
 * {@link IntelligenceListResponseBody} extends {@link TeaModel}
 *
 * <p>IntelligenceListResponseBody</p>
 */
public class IntelligenceListResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AccessDeniedDetail")
    private String accessDeniedDetail;

    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private java.util.List<Data> data;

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

    private IntelligenceListResponseBody(Builder builder) {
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

    public static IntelligenceListResponseBody create() {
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
    public java.util.List<Data> getData() {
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
        private java.util.List<Data> data; 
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

        private Builder(IntelligenceListResponseBody model) {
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
         * <p>The details of the access denial when the RAM user does not have the required permissions.</p>
         * 
         * <strong>example:</strong>
         * <p>None</p>
         */
        public Builder accessDeniedDetail(String accessDeniedDetail) {
            this.accessDeniedDetail = accessDeniedDetail;
            return this;
        }

        /**
         * <p>The error code. Valid values:</p>
         * <ul>
         * <li>200: OK.</li>
         * <li>1109: System error.</li>
         * </ul>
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
        public Builder data(java.util.List<Data> data) {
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
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * Msg.
         */
        public Builder msg(String msg) {
            this.msg = msg;
            return this;
        }

        /**
         * <p>The cursor for the next page. An empty value indicates that all data has been read.</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The pagination information of the legacy API.</p>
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
         * <p>01A1570A-43FA-5120-844F-C1327E1392D8</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder total(Integer total) {
            this.total = total;
            return this;
        }

        public IntelligenceListResponseBody build() {
            return new IntelligenceListResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link IntelligenceListResponseBody} extends {@link TeaModel}
     *
     * <p>IntelligenceListResponseBody</p>
     */
    public static class IntelligenceList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BusinessRelationType")
        private Integer businessRelationType;

        @com.aliyun.core.annotation.NameInMap("CustomerName")
        private String customerName;

        @com.aliyun.core.annotation.NameInMap("GmtCreate")
        private String gmtCreate;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("IntelligenceId")
        private String intelligenceId;

        @com.aliyun.core.annotation.NameInMap("IntelligenceName")
        private String intelligenceName;

        @com.aliyun.core.annotation.NameInMap("IntelligenceStatus")
        private Integer intelligenceStatus;

        @com.aliyun.core.annotation.NameInMap("IntelligenceType")
        private Integer intelligenceType;

        @com.aliyun.core.annotation.NameInMap("RecommendReason")
        private String recommendReason;

        @com.aliyun.core.annotation.NameInMap("Uid")
        private Long uid;

        private IntelligenceList(Builder builder) {
            this.businessRelationType = builder.businessRelationType;
            this.customerName = builder.customerName;
            this.gmtCreate = builder.gmtCreate;
            this.id = builder.id;
            this.intelligenceId = builder.intelligenceId;
            this.intelligenceName = builder.intelligenceName;
            this.intelligenceStatus = builder.intelligenceStatus;
            this.intelligenceType = builder.intelligenceType;
            this.recommendReason = builder.recommendReason;
            this.uid = builder.uid;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static IntelligenceList create() {
            return builder().build();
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
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return intelligenceId
         */
        public String getIntelligenceId() {
            return this.intelligenceId;
        }

        /**
         * @return intelligenceName
         */
        public String getIntelligenceName() {
            return this.intelligenceName;
        }

        /**
         * @return intelligenceStatus
         */
        public Integer getIntelligenceStatus() {
            return this.intelligenceStatus;
        }

        /**
         * @return intelligenceType
         */
        public Integer getIntelligenceType() {
            return this.intelligenceType;
        }

        /**
         * @return recommendReason
         */
        public String getRecommendReason() {
            return this.recommendReason;
        }

        /**
         * @return uid
         */
        public Long getUid() {
            return this.uid;
        }

        public static final class Builder {
            private Integer businessRelationType; 
            private String customerName; 
            private String gmtCreate; 
            private Long id; 
            private String intelligenceId; 
            private String intelligenceName; 
            private Integer intelligenceStatus; 
            private Integer intelligenceType; 
            private String recommendReason; 
            private Long uid; 

            private Builder() {
            } 

            private Builder(IntelligenceList model) {
                this.businessRelationType = model.businessRelationType;
                this.customerName = model.customerName;
                this.gmtCreate = model.gmtCreate;
                this.id = model.id;
                this.intelligenceId = model.intelligenceId;
                this.intelligenceName = model.intelligenceName;
                this.intelligenceStatus = model.intelligenceStatus;
                this.intelligenceType = model.intelligenceType;
                this.recommendReason = model.recommendReason;
                this.uid = model.uid;
            } 

            /**
             * <p>The account relation type. Valid values:</p>
             * <ul>
             * <li>1: Cloud relation.</li>
             * <li>2: MaaS relation.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder businessRelationType(Integer businessRelationType) {
                this.businessRelationType = businessRelationType;
                return this;
            }

            /**
             * <p>The customer name.</p>
             * 
             * <strong>example:</strong>
             * <p>XXX Co., Ltd</p>
             */
            public Builder customerName(String customerName) {
                this.customerName = customerName;
                return this;
            }

            /**
             * <p>The creation time.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-06-09 10:12:53</p>
             */
            public Builder gmtCreate(String gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The intelligence ID.</p>
             * 
             * <strong>example:</strong>
             * <p>1819180</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The original intelligence ID in the intelligence system.</p>
             */
            public Builder intelligenceId(String intelligenceId) {
                this.intelligenceId = intelligenceId;
                return this;
            }

            /**
             * <p>The intelligence name.</p>
             * 
             * <strong>example:</strong>
             * <p>Customers with insufficient MaaS-Qoder seats - Enterprise</p>
             */
            public Builder intelligenceName(String intelligenceName) {
                this.intelligenceName = intelligenceName;
                return this;
            }

            /**
             * <p>The intelligence status. Valid values:</p>
             * <ul>
             * <li>1: Unprocessed.</li>
             * <li>2: Following up.</li>
             * <li>3: Not interested.</li>
             * <li>4: Interested.</li>
             * <li>5: Invalid.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder intelligenceStatus(Integer intelligenceStatus) {
                this.intelligenceStatus = intelligenceStatus;
                return this;
            }

            /**
             * <p>The intelligence type. Valid values:</p>
             * <ul>
             * <li>1: Customer.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder intelligenceType(Integer intelligenceType) {
                this.intelligenceType = intelligenceType;
                return this;
            }

            /**
             * <p>The recommendation reason.</p>
             * 
             * <strong>example:</strong>
             * <p>The customer has invoked the qwen3.8-max model in the last 7 days. Follow up on the MaaS opportunity for the customer</p>
             */
            public Builder recommendReason(String recommendReason) {
                this.recommendReason = recommendReason;
                return this;
            }

            /**
             * <p>The customer UID.</p>
             * 
             * <strong>example:</strong>
             * <p>1816896780933758</p>
             */
            public Builder uid(Long uid) {
                this.uid = uid;
                return this;
            }

            public IntelligenceList build() {
                return new IntelligenceList(this);
            } 

        } 

    }
    /**
     * 
     * {@link IntelligenceListResponseBody} extends {@link TeaModel}
     *
     * <p>IntelligenceListResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AccountName")
        private String accountName;

        @com.aliyun.core.annotation.NameInMap("BusinessRelationType")
        private Integer businessRelationType;

        @com.aliyun.core.annotation.NameInMap("CustomerName")
        private String customerName;

        @com.aliyun.core.annotation.NameInMap("EmployeeAccountName")
        private String employeeAccountName;

        @com.aliyun.core.annotation.NameInMap("FollowDays")
        private Integer followDays;

        @com.aliyun.core.annotation.NameInMap("GmtCreate")
        private String gmtCreate;

        @com.aliyun.core.annotation.NameInMap("GroupId")
        private Long groupId;

        @com.aliyun.core.annotation.NameInMap("GroupStatus")
        private Integer groupStatus;

        @com.aliyun.core.annotation.NameInMap("IntelligenceCount")
        private Integer intelligenceCount;

        @com.aliyun.core.annotation.NameInMap("IntelligenceList")
        private java.util.List<IntelligenceList> intelligenceList;

        @com.aliyun.core.annotation.NameInMap("LatestIntelligenceTime")
        private String latestIntelligenceTime;

        @com.aliyun.core.annotation.NameInMap("PartnerPk")
        private Long partnerPk;

        @com.aliyun.core.annotation.NameInMap("Uid")
        private Long uid;

        private Data(Builder builder) {
            this.accountName = builder.accountName;
            this.businessRelationType = builder.businessRelationType;
            this.customerName = builder.customerName;
            this.employeeAccountName = builder.employeeAccountName;
            this.followDays = builder.followDays;
            this.gmtCreate = builder.gmtCreate;
            this.groupId = builder.groupId;
            this.groupStatus = builder.groupStatus;
            this.intelligenceCount = builder.intelligenceCount;
            this.intelligenceList = builder.intelligenceList;
            this.latestIntelligenceTime = builder.latestIntelligenceTime;
            this.partnerPk = builder.partnerPk;
            this.uid = builder.uid;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return accountName
         */
        public String getAccountName() {
            return this.accountName;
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
         * @return employeeAccountName
         */
        public String getEmployeeAccountName() {
            return this.employeeAccountName;
        }

        /**
         * @return followDays
         */
        public Integer getFollowDays() {
            return this.followDays;
        }

        /**
         * @return gmtCreate
         */
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        /**
         * @return groupId
         */
        public Long getGroupId() {
            return this.groupId;
        }

        /**
         * @return groupStatus
         */
        public Integer getGroupStatus() {
            return this.groupStatus;
        }

        /**
         * @return intelligenceCount
         */
        public Integer getIntelligenceCount() {
            return this.intelligenceCount;
        }

        /**
         * @return intelligenceList
         */
        public java.util.List<IntelligenceList> getIntelligenceList() {
            return this.intelligenceList;
        }

        /**
         * @return latestIntelligenceTime
         */
        public String getLatestIntelligenceTime() {
            return this.latestIntelligenceTime;
        }

        /**
         * @return partnerPk
         */
        public Long getPartnerPk() {
            return this.partnerPk;
        }

        /**
         * @return uid
         */
        public Long getUid() {
            return this.uid;
        }

        public static final class Builder {
            private String accountName; 
            private Integer businessRelationType; 
            private String customerName; 
            private String employeeAccountName; 
            private Integer followDays; 
            private String gmtCreate; 
            private Long groupId; 
            private Integer groupStatus; 
            private Integer intelligenceCount; 
            private java.util.List<IntelligenceList> intelligenceList; 
            private String latestIntelligenceTime; 
            private Long partnerPk; 
            private Long uid; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.accountName = model.accountName;
                this.businessRelationType = model.businessRelationType;
                this.customerName = model.customerName;
                this.employeeAccountName = model.employeeAccountName;
                this.followDays = model.followDays;
                this.gmtCreate = model.gmtCreate;
                this.groupId = model.groupId;
                this.groupStatus = model.groupStatus;
                this.intelligenceCount = model.intelligenceCount;
                this.intelligenceList = model.intelligenceList;
                this.latestIntelligenceTime = model.latestIntelligenceTime;
                this.partnerPk = model.partnerPk;
                this.uid = model.uid;
            } 

            /**
             * <p>The Alibaba Cloud logon name of the customer that corresponds to the UID.</p>
             * 
             * <strong>example:</strong>
             * <p>testdb_user</p>
             */
            public Builder accountName(String accountName) {
                this.accountName = accountName;
                return this;
            }

            /**
             * <p>The account relation type. Valid values:</p>
             * <ul>
             * <li>1: Cloud relation.</li>
             * <li>2: MaaS relation.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder businessRelationType(Integer businessRelationType) {
                this.businessRelationType = businessRelationType;
                return this;
            }

            /**
             * <p>The customer name.</p>
             * 
             * <strong>example:</strong>
             * <p>XXXX Co., Ltd</p>
             */
            public Builder customerName(String customerName) {
                this.customerName = customerName;
                return this;
            }

            /**
             * <p>The names of the employees following up. Multiple names are separated by commas.</p>
             * 
             * <strong>example:</strong>
             * <p>abc</p>
             */
            public Builder employeeAccountName(String employeeAccountName) {
                this.employeeAccountName = employeeAccountName;
                return this;
            }

            /**
             * <p>The follow-up duration in business days. This value is calculated only when GroupStatus is 2. Otherwise, the value is null.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder followDays(Integer followDays) {
                this.followDays = followDays;
                return this;
            }

            /**
             * <p>The time when the group was created.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-05-07 10:27:46</p>
             */
            public Builder gmtCreate(String gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The group ID.</p>
             * 
             * <strong>example:</strong>
             * <p>102927</p>
             */
            public Builder groupId(Long groupId) {
                this.groupId = groupId;
                return this;
            }

            /**
             * <p>The group status. Valid values:</p>
             * <ul>
             * <li>1: Unprocessed.</li>
             * <li>2: Following up.</li>
             * <li>3: Not interested.</li>
             * <li>4: Interested.</li>
             * <li>5: Invalid.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder groupStatus(Integer groupStatus) {
                this.groupStatus = groupStatus;
                return this;
            }

            /**
             * <p>The number of intelligence items in the group.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder intelligenceCount(Integer intelligenceCount) {
                this.intelligenceCount = intelligenceCount;
                return this;
            }

            /**
             * <p>The intelligence details in the group.</p>
             * 
             * <strong>example:</strong>
             * <p>[]</p>
             */
            public Builder intelligenceList(java.util.List<IntelligenceList> intelligenceList) {
                this.intelligenceList = intelligenceList;
                return this;
            }

            /**
             * <p>The time of the latest intelligence item. This field is used for sorting the list.</p>
             */
            public Builder latestIntelligenceTime(String latestIntelligenceTime) {
                this.latestIntelligenceTime = latestIntelligenceTime;
                return this;
            }

            /**
             * <p>The partner PK.</p>
             * 
             * <strong>example:</strong>
             * <p>1235461276521</p>
             */
            public Builder partnerPk(Long partnerPk) {
                this.partnerPk = partnerPk;
                return this;
            }

            /**
             * <p>The customer UID.</p>
             * 
             * <strong>example:</strong>
             * <p>1647668856741998</p>
             */
            public Builder uid(Long uid) {
                this.uid = uid;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
    /**
     * 
     * {@link IntelligenceListResponseBody} extends {@link TeaModel}
     *
     * <p>IntelligenceListResponseBody</p>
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
             */
            public Builder page(Integer page) {
                this.page = page;
                return this;
            }

            /**
             * <p>The number of entries per page.</p>
             */
            public Builder pageSize(Integer pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            /**
             * <p>The total number of entries.</p>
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
}
