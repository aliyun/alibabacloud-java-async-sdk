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
 * {@link VisitDetailResponseBody} extends {@link TeaModel}
 *
 * <p>VisitDetailResponseBody</p>
 */
public class VisitDetailResponseBody extends TeaModel {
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

    private VisitDetailResponseBody(Builder builder) {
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

    public static VisitDetailResponseBody create() {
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

        private Builder(VisitDetailResponseBody model) {
            this.accessDeniedDetail = model.accessDeniedDetail;
            this.code = model.code;
            this.data = model.data;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.msg = model.msg;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The details of the access denial. This parameter is returned by the POP API when the RAM user does not have the required permissions.</p>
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
         * <p>The HTTP status code returned by the POP API.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The prompt message.</p>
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
         * <p>success</p>
         */
        public Builder msg(String msg) {
            this.msg = msg;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>56379CD4-4405-56CD-B6F7-3ED9C60E8E1D</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public VisitDetailResponseBody build() {
            return new VisitDetailResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link VisitDetailResponseBody} extends {@link TeaModel}
     *
     * <p>VisitDetailResponseBody</p>
     */
    public static class NoteList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BizProgress")
        private String bizProgress;

        @com.aliyun.core.annotation.NameInMap("Contacts")
        private String contacts;

        @com.aliyun.core.annotation.NameInMap("NoteId")
        private String noteId;

        @com.aliyun.core.annotation.NameInMap("NoteTime")
        private String noteTime;

        @com.aliyun.core.annotation.NameInMap("PhoneNumber")
        private String phoneNumber;

        @com.aliyun.core.annotation.NameInMap("PushPlan")
        private String pushPlan;

        private NoteList(Builder builder) {
            this.bizProgress = builder.bizProgress;
            this.contacts = builder.contacts;
            this.noteId = builder.noteId;
            this.noteTime = builder.noteTime;
            this.phoneNumber = builder.phoneNumber;
            this.pushPlan = builder.pushPlan;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static NoteList create() {
            return builder().build();
        }

        /**
         * @return bizProgress
         */
        public String getBizProgress() {
            return this.bizProgress;
        }

        /**
         * @return contacts
         */
        public String getContacts() {
            return this.contacts;
        }

        /**
         * @return noteId
         */
        public String getNoteId() {
            return this.noteId;
        }

        /**
         * @return noteTime
         */
        public String getNoteTime() {
            return this.noteTime;
        }

        /**
         * @return phoneNumber
         */
        public String getPhoneNumber() {
            return this.phoneNumber;
        }

        /**
         * @return pushPlan
         */
        public String getPushPlan() {
            return this.pushPlan;
        }

        public static final class Builder {
            private String bizProgress; 
            private String contacts; 
            private String noteId; 
            private String noteTime; 
            private String phoneNumber; 
            private String pushPlan; 

            private Builder() {
            } 

            private Builder(NoteList model) {
                this.bizProgress = model.bizProgress;
                this.contacts = model.contacts;
                this.noteId = model.noteId;
                this.noteTime = model.noteTime;
                this.phoneNumber = model.phoneNumber;
                this.pushPlan = model.pushPlan;
            } 

            /**
             * <p>The business progress.</p>
             * 
             * <strong>example:</strong>
             * <p>None</p>
             */
            public Builder bizProgress(String bizProgress) {
                this.bizProgress = bizProgress;
                return this;
            }

            /**
             * <p>The contact.</p>
             * 
             * <strong>example:</strong>
             * <p>Zhang San</p>
             */
            public Builder contacts(String contacts) {
                this.contacts = contacts;
                return this;
            }

            /**
             * <p>The ID of the note.</p>
             * 
             * <strong>example:</strong>
             * <p>4211963</p>
             */
            public Builder noteId(String noteId) {
                this.noteId = noteId;
                return this;
            }

            /**
             * <p>The time when the note was created.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-01 11:00:01</p>
             */
            public Builder noteTime(String noteTime) {
                this.noteTime = noteTime;
                return this;
            }

            /**
             * <p>The phone number.</p>
             * 
             * <strong>example:</strong>
             * <p>18518886666</p>
             */
            public Builder phoneNumber(String phoneNumber) {
                this.phoneNumber = phoneNumber;
                return this;
            }

            /**
             * <p>The plan for the next step.</p>
             * 
             * <strong>example:</strong>
             * <p>Conduct a POC test</p>
             */
            public Builder pushPlan(String pushPlan) {
                this.pushPlan = pushPlan;
                return this;
            }

            public NoteList build() {
                return new NoteList(this);
            } 

        } 

    }
    /**
     * 
     * {@link VisitDetailResponseBody} extends {@link TeaModel}
     *
     * <p>VisitDetailResponseBody</p>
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

        @com.aliyun.core.annotation.NameInMap("NoteList")
        private java.util.List<NoteList> noteList;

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

        private Data(Builder builder) {
            this.checkInTime = builder.checkInTime;
            this.creatorId = builder.creatorId;
            this.creatorName = builder.creatorName;
            this.customerAccount = builder.customerAccount;
            this.customerName = builder.customerName;
            this.customerUid = builder.customerUid;
            this.noteList = builder.noteList;
            this.partnerUid = builder.partnerUid;
            this.status = builder.status;
            this.visitAddress = builder.visitAddress;
            this.visitDate = builder.visitDate;
            this.visitId = builder.visitId;
            this.visitTitle = builder.visitTitle;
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
         * @return noteList
         */
        public java.util.List<NoteList> getNoteList() {
            return this.noteList;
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

        public static final class Builder {
            private String checkInTime; 
            private Long creatorId; 
            private String creatorName; 
            private String customerAccount; 
            private String customerName; 
            private Long customerUid; 
            private java.util.List<NoteList> noteList; 
            private Long partnerUid; 
            private Integer status; 
            private String visitAddress; 
            private String visitDate; 
            private Long visitId; 
            private String visitTitle; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.checkInTime = model.checkInTime;
                this.creatorId = model.creatorId;
                this.creatorName = model.creatorName;
                this.customerAccount = model.customerAccount;
                this.customerName = model.customerName;
                this.customerUid = model.customerUid;
                this.noteList = model.noteList;
                this.partnerUid = model.partnerUid;
                this.status = model.status;
                this.visitAddress = model.visitAddress;
                this.visitDate = model.visitDate;
                this.visitId = model.visitId;
                this.visitTitle = model.visitTitle;
            } 

            /**
             * <p>The check-in time.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-01 10:00:01</p>
             */
            public Builder checkInTime(String checkInTime) {
                this.checkInTime = checkInTime;
                return this;
            }

            /**
             * <p>The RAM UID of the visitor.</p>
             * 
             * <strong>example:</strong>
             * <p>1210309446492139</p>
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
             * <p>The account of the customer.</p>
             * 
             * <strong>example:</strong>
             * <p>test_123</p>
             */
            public Builder customerAccount(String customerAccount) {
                this.customerAccount = customerAccount;
                return this;
            }

            /**
             * <p>The name of the customer.</p>
             * 
             * <strong>example:</strong>
             * <p>XXXX Co., Ltd</p>
             */
            public Builder customerName(String customerName) {
                this.customerName = customerName;
                return this;
            }

            /**
             * <p>The UID of the customer.</p>
             * 
             * <strong>example:</strong>
             * <p>1271202085096245</p>
             */
            public Builder customerUid(Long customerUid) {
                this.customerUid = customerUid;
                return this;
            }

            /**
             * <p>The list of visit notes. This list is retrieved from the Devata visit basic service and is empty if the query fails.</p>
             */
            public Builder noteList(java.util.List<NoteList> noteList) {
                this.noteList = noteList;
                return this;
            }

            /**
             * <p>The UID of the primary account of the partner to which the customer belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>1112332432</p>
             */
            public Builder partnerUid(Long partnerUid) {
                this.partnerUid = partnerUid;
                return this;
            }

            /**
             * <p>The status of the visit note. Valid values:</p>
             * <ul>
             * <li>2: Pending recording.</li>
             * <li>3: Recorded.</li>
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
             * <p>The address of the visit.</p>
             * 
             * <strong>example:</strong>
             * <p>XXXX, Chaoyang District, Beijing</p>
             */
            public Builder visitAddress(String visitAddress) {
                this.visitAddress = visitAddress;
                return this;
            }

            /**
             * <p>The date of the visit.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-01</p>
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
             * <p>The title of the visit.</p>
             * 
             * <strong>example:</strong>
             * <p>Routine visit</p>
             */
            public Builder visitTitle(String visitTitle) {
                this.visitTitle = visitTitle;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
