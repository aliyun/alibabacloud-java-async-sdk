// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.wyota20210420.models;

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
 * {@link ListUserInvitationCodesResponseBody} extends {@link TeaModel}
 *
 * <p>ListUserInvitationCodesResponseBody</p>
 */
public class ListUserInvitationCodesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("CurrentPage")
    private Integer currentPage;

    @com.aliyun.core.annotation.NameInMap("Data")
    private java.util.List<Data> data;

    @com.aliyun.core.annotation.NameInMap("HttpStatusCode")
    private Integer httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("IsVip")
    private Integer isVip;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private ListUserInvitationCodesResponseBody(Builder builder) {
        this.code = builder.code;
        this.currentPage = builder.currentPage;
        this.data = builder.data;
        this.httpStatusCode = builder.httpStatusCode;
        this.isVip = builder.isVip;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListUserInvitationCodesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return currentPage
     */
    public Integer getCurrentPage() {
        return this.currentPage;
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
     * @return isVip
     */
    public Integer getIsVip() {
        return this.isVip;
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

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private String code; 
        private Integer currentPage; 
        private java.util.List<Data> data; 
        private Integer httpStatusCode; 
        private Integer isVip; 
        private String message; 
        private String requestId; 
        private Boolean success; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(ListUserInvitationCodesResponseBody model) {
            this.code = model.code;
            this.currentPage = model.currentPage;
            this.data = model.data;
            this.httpStatusCode = model.httpStatusCode;
            this.isVip = model.isVip;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The business error code. This field can be empty if the query is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>PARAM_ERROR</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The current page number. Pages start from 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder currentPage(Integer currentPage) {
            this.currentPage = currentPage;
            return this;
        }

        /**
         * <p>The matched invitation code records on the current page, returned in descending order of record ID.</p>
         */
        public Builder data(java.util.List<Data> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The HTTP status code of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>A reserved field in the paginated response. This value is not set in this operation. Use Status, Expired, and Uuid to determine the invitation code status.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder isVip(Integer isVip) {
            this.isVip = isVip;
            return this;
        }

        /**
         * <p>The business error message. This field can be empty if the query is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>Parameter error</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The unique identifier of the request, which can be used to locate call logs.</p>
         * 
         * <strong>example:</strong>
         * <p>00000000-0000-4000-8000-000000000001</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the query is successful. true indicates success. false indicates failure.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The total number of records that meet the filter conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListUserInvitationCodesResponseBody build() {
            return new ListUserInvitationCodesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListUserInvitationCodesResponseBody} extends {@link TeaModel}
     *
     * <p>ListUserInvitationCodesResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AdDomain")
        private String adDomain;

        @com.aliyun.core.annotation.NameInMap("BindTime")
        private String bindTime;

        @com.aliyun.core.annotation.NameInMap("EndUserId")
        private String endUserId;

        @com.aliyun.core.annotation.NameInMap("ExpireTime")
        private String expireTime;

        @com.aliyun.core.annotation.NameInMap("Expired")
        private Boolean expired;

        @com.aliyun.core.annotation.NameInMap("GmtCreate")
        private String gmtCreate;

        @com.aliyun.core.annotation.NameInMap("InvitationCode")
        private String invitationCode;

        @com.aliyun.core.annotation.NameInMap("Platform")
        private String platform;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("TerminalGroupId")
        private String terminalGroupId;

        @com.aliyun.core.annotation.NameInMap("TerminalGroupName")
        private String terminalGroupName;

        @com.aliyun.core.annotation.NameInMap("UserName")
        private String userName;

        @com.aliyun.core.annotation.NameInMap("UserType")
        private String userType;

        @com.aliyun.core.annotation.NameInMap("Uuid")
        private String uuid;

        @com.aliyun.core.annotation.NameInMap("ValidityMinutes")
        private Integer validityMinutes;

        private Data(Builder builder) {
            this.adDomain = builder.adDomain;
            this.bindTime = builder.bindTime;
            this.endUserId = builder.endUserId;
            this.expireTime = builder.expireTime;
            this.expired = builder.expired;
            this.gmtCreate = builder.gmtCreate;
            this.invitationCode = builder.invitationCode;
            this.platform = builder.platform;
            this.status = builder.status;
            this.terminalGroupId = builder.terminalGroupId;
            this.terminalGroupName = builder.terminalGroupName;
            this.userName = builder.userName;
            this.userType = builder.userType;
            this.uuid = builder.uuid;
            this.validityMinutes = builder.validityMinutes;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return adDomain
         */
        public String getAdDomain() {
            return this.adDomain;
        }

        /**
         * @return bindTime
         */
        public String getBindTime() {
            return this.bindTime;
        }

        /**
         * @return endUserId
         */
        public String getEndUserId() {
            return this.endUserId;
        }

        /**
         * @return expireTime
         */
        public String getExpireTime() {
            return this.expireTime;
        }

        /**
         * @return expired
         */
        public Boolean getExpired() {
            return this.expired;
        }

        /**
         * @return gmtCreate
         */
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        /**
         * @return invitationCode
         */
        public String getInvitationCode() {
            return this.invitationCode;
        }

        /**
         * @return platform
         */
        public String getPlatform() {
            return this.platform;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return terminalGroupId
         */
        public String getTerminalGroupId() {
            return this.terminalGroupId;
        }

        /**
         * @return terminalGroupName
         */
        public String getTerminalGroupName() {
            return this.terminalGroupName;
        }

        /**
         * @return userName
         */
        public String getUserName() {
            return this.userName;
        }

        /**
         * @return userType
         */
        public String getUserType() {
            return this.userType;
        }

        /**
         * @return uuid
         */
        public String getUuid() {
            return this.uuid;
        }

        /**
         * @return validityMinutes
         */
        public Integer getValidityMinutes() {
            return this.validityMinutes;
        }

        public static final class Builder {
            private String adDomain; 
            private String bindTime; 
            private String endUserId; 
            private String expireTime; 
            private Boolean expired; 
            private String gmtCreate; 
            private String invitationCode; 
            private String platform; 
            private String status; 
            private String terminalGroupId; 
            private String terminalGroupName; 
            private String userName; 
            private String userType; 
            private String uuid; 
            private Integer validityMinutes; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.adDomain = model.adDomain;
                this.bindTime = model.bindTime;
                this.endUserId = model.endUserId;
                this.expireTime = model.expireTime;
                this.expired = model.expired;
                this.gmtCreate = model.gmtCreate;
                this.invitationCode = model.invitationCode;
                this.platform = model.platform;
                this.status = model.status;
                this.terminalGroupId = model.terminalGroupId;
                this.terminalGroupName = model.terminalGroupName;
                this.userName = model.userName;
                this.userType = model.userType;
                this.uuid = model.uuid;
                this.validityMinutes = model.validityMinutes;
            } 

            /**
             * <p>The enterprise AD domain name. This field is empty for convenience accounts.</p>
             * 
             * <strong>example:</strong>
             * <p>corp.example.com</p>
             */
            public Builder adDomain(String adDomain) {
                this.adDomain = adDomain;
                return this;
            }

            /**
             * <p>The time when the binding of the code is completed, including the time zone offset. This field is empty if the binding is not completed.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-10-15T08:05:00.000+00:00</p>
             */
            public Builder bindTime(String bindTime) {
                this.bindTime = bindTime;
                return this;
            }

            /**
             * <p>The user logon name corresponding to the code.</p>
             * 
             * <strong>example:</strong>
             * <p>user-001</p>
             */
            public Builder endUserId(String endUserId) {
                this.endUserId = endUserId;
                return this;
            }

            /**
             * <p>The expiration time of the invitation code, including the time zone offset. This field is empty if the code is permanently valid.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-10-16T08:00:00.000+00:00</p>
             */
            public Builder expireTime(String expireTime) {
                this.expireTime = expireTime;
                return this;
            }

            /**
             * <p>The expiration flag determined by the server. true indicates that the code has expired. false indicates that the code has not expired or is permanently valid. To determine the binding result, you must also read Status.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder expired(Boolean expired) {
                this.expired = expired;
                return this;
            }

            /**
             * <p>The creation time of the invitation code, including the time zone offset.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-10-15T08:00:00.000+00:00</p>
             */
            public Builder gmtCreate(String gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The user-specific eight-digit management invitation code, which may contain leading zeros.</p>
             * 
             * <strong>example:</strong>
             * <p>01234567</p>
             */
            public Builder invitationCode(String invitationCode) {
                this.invitationCode = invitationCode;
                return this;
            }

            /**
             * <p>The client platform of the terminal. This field can be empty if platform information is not obtained.</p>
             * 
             * <strong>example:</strong>
             * <p>Windows</p>
             */
            public Builder platform(String platform) {
                this.platform = platform;
                return this;
            }

            /**
             * <p>The usage status of the invitation code. USED indicates that the binding is completed. ACTIVE indicates that the binding is not completed. If the status is ACTIVE and Uuid has a value, it indicates that the device has occupied the code.</p>
             * 
             * <strong>example:</strong>
             * <p>USED</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The ID of the terminal group corresponding to the code.</p>
             * 
             * <strong>example:</strong>
             * <p>tg-example</p>
             */
            public Builder terminalGroupId(String terminalGroupId) {
                this.terminalGroupId = terminalGroupId;
                return this;
            }

            /**
             * <p>The name of the terminal group. This field can be empty if group information is not obtained.</p>
             * 
             * <strong>example:</strong>
             * <p>R&amp;D terminal</p>
             */
            public Builder terminalGroupName(String terminalGroupName) {
                this.terminalGroupName = terminalGroupName;
                return this;
            }

            /**
             * <p>The display name of the user. If the user has a different nickname, both the logon name and the nickname are returned. This field can be empty if user details are not obtained.</p>
             * 
             * <strong>example:</strong>
             * <p>user-001 (Xiaoyun)</p>
             */
            public Builder userName(String userName) {
                this.userName = userName;
                return this;
            }

            /**
             * <p>The account type. Valid values: SIMPLE (convenience account) and AD (enterprise AD domain account).</p>
             * 
             * <strong>example:</strong>
             * <p>AD</p>
             */
            public Builder userType(String userType) {
                this.userType = userType;
                return this;
            }

            /**
             * <p>The UUID of the terminal that occupies or has redeemed the code. An empty value indicates that no device currently occupies the code. If a value is present, check Status to determine whether the binding is completed.</p>
             * 
             * <strong>example:</strong>
             * <p>00000000-0000-4000-8000-000000000002</p>
             */
            public Builder uuid(String uuid) {
                this.uuid = uuid;
                return this;
            }

            /**
             * <p>The validity period of the invitation code, in minutes. A value of -1 indicates that the code is permanently valid.</p>
             * 
             * <strong>example:</strong>
             * <p>1440</p>
             */
            public Builder validityMinutes(Integer validityMinutes) {
                this.validityMinutes = validityMinutes;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
