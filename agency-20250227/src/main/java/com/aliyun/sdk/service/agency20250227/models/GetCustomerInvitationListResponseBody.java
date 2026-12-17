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
 * {@link GetCustomerInvitationListResponseBody} extends {@link TeaModel}
 *
 * <p>GetCustomerInvitationListResponseBody</p>
 */
public class GetCustomerInvitationListResponseBody extends TeaModel {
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

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private GetCustomerInvitationListResponseBody(Builder builder) {
        this.accessDeniedDetail = builder.accessDeniedDetail;
        this.code = builder.code;
        this.data = builder.data;
        this.httpStatusCode = builder.httpStatusCode;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetCustomerInvitationListResponseBody create() {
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
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String accessDeniedDetail; 
        private String code; 
        private java.util.List<Data> data; 
        private Integer httpStatusCode; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(GetCustomerInvitationListResponseBody model) {
            this.accessDeniedDetail = model.accessDeniedDetail;
            this.code = model.code;
            this.data = model.data;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The details of the RAM permission denial.</p>
         * 
         * <strong>example:</strong>
         * <p>None</p>
         */
        public Builder accessDeniedDetail(String accessDeniedDetail) {
            this.accessDeniedDetail = accessDeniedDetail;
            return this;
        }

        /**
         * <p>The result code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The list of invitation records.</p>
         */
        public Builder data(java.util.List<Data> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The HTTP status code. This parameter is returned when permission verification fails.</p>
         * 
         * <strong>example:</strong>
         * <p>400</p>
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
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>2103a30617045934095083027d88c5</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public GetCustomerInvitationListResponseBody build() {
            return new GetCustomerInvitationListResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetCustomerInvitationListResponseBody} extends {@link TeaModel}
     *
     * <p>GetCustomerInvitationListResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CancellationTime")
        private Long cancellationTime;

        @com.aliyun.core.annotation.NameInMap("CancelledBy")
        private String cancelledBy;

        @com.aliyun.core.annotation.NameInMap("CustomerRebateType")
        private Integer customerRebateType;

        @com.aliyun.core.annotation.NameInMap("InvitationEmail")
        private String invitationEmail;

        @com.aliyun.core.annotation.NameInMap("InvitationId")
        private Long invitationId;

        @com.aliyun.core.annotation.NameInMap("InvitationStatus")
        private Integer invitationStatus;

        @com.aliyun.core.annotation.NameInMap("Nickname")
        private String nickname;

        @com.aliyun.core.annotation.NameInMap("RecordId")
        private Long recordId;

        private Data(Builder builder) {
            this.cancellationTime = builder.cancellationTime;
            this.cancelledBy = builder.cancelledBy;
            this.customerRebateType = builder.customerRebateType;
            this.invitationEmail = builder.invitationEmail;
            this.invitationId = builder.invitationId;
            this.invitationStatus = builder.invitationStatus;
            this.nickname = builder.nickname;
            this.recordId = builder.recordId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return cancellationTime
         */
        public Long getCancellationTime() {
            return this.cancellationTime;
        }

        /**
         * @return cancelledBy
         */
        public String getCancelledBy() {
            return this.cancelledBy;
        }

        /**
         * @return customerRebateType
         */
        public Integer getCustomerRebateType() {
            return this.customerRebateType;
        }

        /**
         * @return invitationEmail
         */
        public String getInvitationEmail() {
            return this.invitationEmail;
        }

        /**
         * @return invitationId
         */
        public Long getInvitationId() {
            return this.invitationId;
        }

        /**
         * @return invitationStatus
         */
        public Integer getInvitationStatus() {
            return this.invitationStatus;
        }

        /**
         * @return nickname
         */
        public String getNickname() {
            return this.nickname;
        }

        /**
         * @return recordId
         */
        public Long getRecordId() {
            return this.recordId;
        }

        public static final class Builder {
            private Long cancellationTime; 
            private String cancelledBy; 
            private Integer customerRebateType; 
            private String invitationEmail; 
            private Long invitationId; 
            private Integer invitationStatus; 
            private String nickname; 
            private Long recordId; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.cancellationTime = model.cancellationTime;
                this.cancelledBy = model.cancelledBy;
                this.customerRebateType = model.customerRebateType;
                this.invitationEmail = model.invitationEmail;
                this.invitationId = model.invitationId;
                this.invitationStatus = model.invitationStatus;
                this.nickname = model.nickname;
                this.recordId = model.recordId;
            } 

            /**
             * <p>The time when the invitation was canceled. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1741008566000</p>
             */
            public Builder cancellationTime(Long cancellationTime) {
                this.cancellationTime = cancellationTime;
                return this;
            }

            /**
             * <p>The user who canceled the invitation. The value can be the logon name of the Alibaba Cloud account or the name of a RAM user.</p>
             * 
             * <strong>example:</strong>
             * <p>test_123</p>
             */
            public Builder cancelledBy(String cancelledBy) {
                this.cancelledBy = cancelledBy;
                return this;
            }

            /**
             * <p>The transaction mode. Valid values:</p>
             * <ul>
             * <li>1: Domestic agency.</li>
             * <li>2: Domestic payment on behalf.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder customerRebateType(Integer customerRebateType) {
                this.customerRebateType = customerRebateType;
                return this;
            }

            /**
             * <p>The invitation email address.</p>
             * 
             * <strong>example:</strong>
             * <p>test****@example.com</p>
             */
            public Builder invitationEmail(String invitationEmail) {
                this.invitationEmail = invitationEmail;
                return this;
            }

            /**
             * <p>The ID of the invitation record.</p>
             * 
             * <strong>example:</strong>
             * <p>20001</p>
             */
            public Builder invitationId(Long invitationId) {
                this.invitationId = invitationId;
                return this;
            }

            /**
             * <p>The invitation status. Valid values:</p>
             * <ul>
             * <li>0: Pending registration.</li>
             * <li>2: Registered.</li>
             * <li>5: Canceled.</li>
             * <li>9: Associated.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>9</p>
             */
            public Builder invitationStatus(Integer invitationStatus) {
                this.invitationStatus = invitationStatus;
                return this;
            }

            /**
             * <p>The nickname.</p>
             * 
             * <strong>example:</strong>
             * <p>Zhang San</p>
             */
            public Builder nickname(String nickname) {
                this.nickname = nickname;
                return this;
            }

            /**
             * <p>The ID of the registration record.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder recordId(Long recordId) {
                this.recordId = recordId;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
