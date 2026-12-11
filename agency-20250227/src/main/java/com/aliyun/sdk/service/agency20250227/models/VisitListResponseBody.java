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
 * {@link VisitListResponseBody} extends {@link TeaModel}
 *
 * <p>VisitListResponseBody</p>
 */
public class VisitListResponseBody extends TeaModel {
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

    @com.aliyun.core.annotation.NameInMap("PageNo")
    private Integer pageNo;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Total")
    private Integer total;

    private VisitListResponseBody(Builder builder) {
        this.accessDeniedDetail = builder.accessDeniedDetail;
        this.code = builder.code;
        this.data = builder.data;
        this.httpStatusCode = builder.httpStatusCode;
        this.message = builder.message;
        this.msg = builder.msg;
        this.pageNo = builder.pageNo;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.total = builder.total;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static VisitListResponseBody create() {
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
        private Integer pageNo; 
        private Integer pageSize; 
        private String requestId; 
        private Integer total; 

        private Builder() {
        } 

        private Builder(VisitListResponseBody model) {
            this.accessDeniedDetail = model.accessDeniedDetail;
            this.code = model.code;
            this.data = model.data;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.msg = model.msg;
            this.pageNo = model.pageNo;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.total = model.total;
        } 

        /**
         * <p>The details of the access denial. This parameter is returned when the RAM user does not have the required permissions.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        public Builder accessDeniedDetail(String accessDeniedDetail) {
            this.accessDeniedDetail = accessDeniedDetail;
            return this;
        }

        /**
         * <p>The status code of the response. A value of 200 indicates success.</p>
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
         * <p>The HTTP status code returned by the API.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The result message.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The prompt message. This parameter is the same as Message.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        public Builder msg(String msg) {
            this.msg = msg;
            return this;
        }

        /**
         * <p>The page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNo(Integer pageNo) {
            this.pageNo = pageNo;
            return this;
        }

        /**
         * <p>The page size.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>RequestId</p>
         * 
         * <strong>example:</strong>
         * <p>01A017C1-5A89-56EB-B652-E7FA2EF6164A</p>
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

        public VisitListResponseBody build() {
            return new VisitListResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link VisitListResponseBody} extends {@link TeaModel}
     *
     * <p>VisitListResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CheckInTime")
        private String checkInTime;

        @com.aliyun.core.annotation.NameInMap("CreatorId")
        private Long creatorId;

        @com.aliyun.core.annotation.NameInMap("CreatorName")
        private String creatorName;

        @com.aliyun.core.annotation.NameInMap("CustomerAccount")
        private String customerAccount;

        @com.aliyun.core.annotation.NameInMap("CustomerName")
        private String customerName;

        @com.aliyun.core.annotation.NameInMap("CustomerUid")
        private Long customerUid;

        @com.aliyun.core.annotation.NameInMap("EvolveId")
        private Long evolveId;

        @com.aliyun.core.annotation.NameInMap("EvolveTime")
        private String evolveTime;

        @com.aliyun.core.annotation.NameInMap("PartnerUid")
        private Long partnerUid;

        @com.aliyun.core.annotation.NameInMap("Status")
        private Integer status;

        @com.aliyun.core.annotation.NameInMap("VisitAddress")
        private String visitAddress;

        @com.aliyun.core.annotation.NameInMap("VisitDate")
        private String visitDate;

        @com.aliyun.core.annotation.NameInMap("VisitId")
        private Long visitId;

        @com.aliyun.core.annotation.NameInMap("VisitTitle")
        private String visitTitle;

        @com.aliyun.core.annotation.NameInMap("VisitType")
        private Integer visitType;

        private Data(Builder builder) {
            this.checkInTime = builder.checkInTime;
            this.creatorId = builder.creatorId;
            this.creatorName = builder.creatorName;
            this.customerAccount = builder.customerAccount;
            this.customerName = builder.customerName;
            this.customerUid = builder.customerUid;
            this.evolveId = builder.evolveId;
            this.evolveTime = builder.evolveTime;
            this.partnerUid = builder.partnerUid;
            this.status = builder.status;
            this.visitAddress = builder.visitAddress;
            this.visitDate = builder.visitDate;
            this.visitId = builder.visitId;
            this.visitTitle = builder.visitTitle;
            this.visitType = builder.visitType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return checkInTime
         */
        public String getCheckInTime() {
            return this.checkInTime;
        }

        /**
         * @return creatorId
         */
        public Long getCreatorId() {
            return this.creatorId;
        }

        /**
         * @return creatorName
         */
        public String getCreatorName() {
            return this.creatorName;
        }

        /**
         * @return customerAccount
         */
        public String getCustomerAccount() {
            return this.customerAccount;
        }

        /**
         * @return customerName
         */
        public String getCustomerName() {
            return this.customerName;
        }

        /**
         * @return customerUid
         */
        public Long getCustomerUid() {
            return this.customerUid;
        }

        /**
         * @return evolveId
         */
        public Long getEvolveId() {
            return this.evolveId;
        }

        /**
         * @return evolveTime
         */
        public String getEvolveTime() {
            return this.evolveTime;
        }

        /**
         * @return partnerUid
         */
        public Long getPartnerUid() {
            return this.partnerUid;
        }

        /**
         * @return status
         */
        public Integer getStatus() {
            return this.status;
        }

        /**
         * @return visitAddress
         */
        public String getVisitAddress() {
            return this.visitAddress;
        }

        /**
         * @return visitDate
         */
        public String getVisitDate() {
            return this.visitDate;
        }

        /**
         * @return visitId
         */
        public Long getVisitId() {
            return this.visitId;
        }

        /**
         * @return visitTitle
         */
        public String getVisitTitle() {
            return this.visitTitle;
        }

        /**
         * @return visitType
         */
        public Integer getVisitType() {
            return this.visitType;
        }

        public static final class Builder {
            private String checkInTime; 
            private Long creatorId; 
            private String creatorName; 
            private String customerAccount; 
            private String customerName; 
            private Long customerUid; 
            private Long evolveId; 
            private String evolveTime; 
            private Long partnerUid; 
            private Integer status; 
            private String visitAddress; 
            private String visitDate; 
            private Long visitId; 
            private String visitTitle; 
            private Integer visitType; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.checkInTime = model.checkInTime;
                this.creatorId = model.creatorId;
                this.creatorName = model.creatorName;
                this.customerAccount = model.customerAccount;
                this.customerName = model.customerName;
                this.customerUid = model.customerUid;
                this.evolveId = model.evolveId;
                this.evolveTime = model.evolveTime;
                this.partnerUid = model.partnerUid;
                this.status = model.status;
                this.visitAddress = model.visitAddress;
                this.visitDate = model.visitDate;
                this.visitId = model.visitId;
                this.visitTitle = model.visitTitle;
                this.visitType = model.visitType;
            } 

            /**
             * <p>The check-in time.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-01-01 10:00:00</p>
             */
            public Builder checkInTime(String checkInTime) {
                this.checkInTime = checkInTime;
                return this;
            }

            /**
             * <p>The RAM UID of the visitor.</p>
             * 
             * <strong>example:</strong>
             * <p>234332212221</p>
             */
            public Builder creatorId(Long creatorId) {
                this.creatorId = creatorId;
                return this;
            }

            /**
             * <p>The name of the visitor.</p>
             * 
             * <strong>example:</strong>
             * <p>Zhang San</p>
             */
            public Builder creatorName(String creatorName) {
                this.creatorName = creatorName;
                return this;
            }

            /**
             * <p>The customer account.</p>
             * 
             * <strong>example:</strong>
             * <p>test_123</p>
             */
            public Builder customerAccount(String customerAccount) {
                this.customerAccount = customerAccount;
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
             * <p>The customer UID.</p>
             * 
             * <strong>example:</strong>
             * <p>1271202085096245</p>
             */
            public Builder customerUid(Long customerUid) {
                this.customerUid = customerUid;
                return this;
            }

            /**
             * <p>The ID of the note associated with this visit.</p>
             * 
             * <strong>example:</strong>
             * <p>12345</p>
             */
            public Builder evolveId(Long evolveId) {
                this.evolveId = evolveId;
                return this;
            }

            /**
             * <p>The time when the note is recorded.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-01-01 10:00:00</p>
             */
            public Builder evolveTime(String evolveTime) {
                this.evolveTime = evolveTime;
                return this;
            }

            /**
             * <p>The partner UID.</p>
             * 
             * <strong>example:</strong>
             * <p>1112332432</p>
             */
            public Builder partnerUid(Long partnerUid) {
                this.partnerUid = partnerUid;
                return this;
            }

            /**
             * <p>The status of the visit note.</p>
             * <ul>
             * <li>2: No note recorded.</li>
             * <li>3: Note recorded.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder status(Integer status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The visit address.</p>
             * 
             * <strong>example:</strong>
             * <p>XXX, Chaoyang District, Beijing</p>
             */
            public Builder visitAddress(String visitAddress) {
                this.visitAddress = visitAddress;
                return this;
            }

            /**
             * <p>The visit date.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-01-01</p>
             */
            public Builder visitDate(String visitDate) {
                this.visitDate = visitDate;
                return this;
            }

            /**
             * <p>The visit ID.</p>
             * 
             * <strong>example:</strong>
             * <p>1234</p>
             */
            public Builder visitId(Long visitId) {
                this.visitId = visitId;
                return this;
            }

            /**
             * <p>The visit title.</p>
             * 
             * <strong>example:</strong>
             * <p>Routine visit</p>
             */
            public Builder visitTitle(String visitTitle) {
                this.visitTitle = visitTitle;
                return this;
            }

            /**
             * <p>The visit scenario.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder visitType(Integer visitType) {
                this.visitType = visitType;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
