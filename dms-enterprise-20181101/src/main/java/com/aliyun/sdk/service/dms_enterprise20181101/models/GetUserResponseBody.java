// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dms_enterprise20181101.models;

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
 * {@link GetUserResponseBody} extends {@link TeaModel}
 *
 * <p>GetUserResponseBody</p>
 */
public class GetUserResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ErrorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("ErrorMessage")
    private String errorMessage;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("User")
    private User user;

    private GetUserResponseBody(Builder builder) {
        this.errorCode = builder.errorCode;
        this.errorMessage = builder.errorMessage;
        this.requestId = builder.requestId;
        this.success = builder.success;
        this.user = builder.user;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetUserResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return errorCode
     */
    public String getErrorCode() {
        return this.errorCode;
    }

    /**
     * @return errorMessage
     */
    public String getErrorMessage() {
        return this.errorMessage;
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
     * @return user
     */
    public User getUser() {
        return this.user;
    }

    public static final class Builder {
        private String errorCode; 
        private String errorMessage; 
        private String requestId; 
        private Boolean success; 
        private User user; 

        private Builder() {
        } 

        private Builder(GetUserResponseBody model) {
            this.errorCode = model.errorCode;
            this.errorMessage = model.errorMessage;
            this.requestId = model.requestId;
            this.success = model.success;
            this.user = model.user;
        } 

        /**
         * <p>The error code.</p>
         * 
         * <strong>example:</strong>
         * <p>UnknownError</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>Unknown server error</p>
         */
        public Builder errorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>804BB128-CAFA-5DD0-BA1E-43DDE488****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Specifies whether the request is successful. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: The request is successful.</li>
         * <li><strong>false</strong>: The request fails.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The user information.</p>
         */
        public Builder user(User user) {
            this.user = user;
            return this;
        }

        public GetUserResponseBody build() {
            return new GetUserResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetUserResponseBody} extends {@link TeaModel}
     *
     * <p>GetUserResponseBody</p>
     */
    public static class RoleIdList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("RoleIds")
        private java.util.List<Integer> roleIds;

        private RoleIdList(Builder builder) {
            this.roleIds = builder.roleIds;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RoleIdList create() {
            return builder().build();
        }

        /**
         * @return roleIds
         */
        public java.util.List<Integer> getRoleIds() {
            return this.roleIds;
        }

        public static final class Builder {
            private java.util.List<Integer> roleIds; 

            private Builder() {
            } 

            private Builder(RoleIdList model) {
                this.roleIds = model.roleIds;
            } 

            /**
             * RoleIds.
             */
            public Builder roleIds(java.util.List<Integer> roleIds) {
                this.roleIds = roleIds;
                return this;
            }

            public RoleIdList build() {
                return new RoleIdList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetUserResponseBody} extends {@link TeaModel}
     *
     * <p>GetUserResponseBody</p>
     */
    public static class RoleNameList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("RoleNames")
        private java.util.List<String> roleNames;

        private RoleNameList(Builder builder) {
            this.roleNames = builder.roleNames;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RoleNameList create() {
            return builder().build();
        }

        /**
         * @return roleNames
         */
        public java.util.List<String> getRoleNames() {
            return this.roleNames;
        }

        public static final class Builder {
            private java.util.List<String> roleNames; 

            private Builder() {
            } 

            private Builder(RoleNameList model) {
                this.roleNames = model.roleNames;
            } 

            /**
             * RoleNames.
             */
            public Builder roleNames(java.util.List<String> roleNames) {
                this.roleNames = roleNames;
                return this;
            }

            public RoleNameList build() {
                return new RoleNameList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetUserResponseBody} extends {@link TeaModel}
     *
     * <p>GetUserResponseBody</p>
     */
    public static class User extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CurExecuteCount")
        private Long curExecuteCount;

        @com.aliyun.core.annotation.NameInMap("CurResultCount")
        private Long curResultCount;

        @com.aliyun.core.annotation.NameInMap("DingRobot")
        private String dingRobot;

        @com.aliyun.core.annotation.NameInMap("Email")
        private String email;

        @com.aliyun.core.annotation.NameInMap("LastLoginTime")
        private String lastLoginTime;

        @com.aliyun.core.annotation.NameInMap("MaxExecuteCount")
        private Long maxExecuteCount;

        @com.aliyun.core.annotation.NameInMap("MaxResultCount")
        private Long maxResultCount;

        @com.aliyun.core.annotation.NameInMap("Mobile")
        private String mobile;

        @com.aliyun.core.annotation.NameInMap("NickName")
        private String nickName;

        @com.aliyun.core.annotation.NameInMap("NotificationMode")
        private String notificationMode;

        @com.aliyun.core.annotation.NameInMap("ParentUid")
        private Long parentUid;

        @com.aliyun.core.annotation.NameInMap("RoleIdList")
        private RoleIdList roleIdList;

        @com.aliyun.core.annotation.NameInMap("RoleNameList")
        private RoleNameList roleNameList;

        @com.aliyun.core.annotation.NameInMap("SignatureMethod")
        private String signatureMethod;

        @com.aliyun.core.annotation.NameInMap("State")
        private String state;

        @com.aliyun.core.annotation.NameInMap("Uid")
        private String uid;

        @com.aliyun.core.annotation.NameInMap("UserId")
        private String userId;

        @com.aliyun.core.annotation.NameInMap("Webhook")
        private String webhook;

        private User(Builder builder) {
            this.curExecuteCount = builder.curExecuteCount;
            this.curResultCount = builder.curResultCount;
            this.dingRobot = builder.dingRobot;
            this.email = builder.email;
            this.lastLoginTime = builder.lastLoginTime;
            this.maxExecuteCount = builder.maxExecuteCount;
            this.maxResultCount = builder.maxResultCount;
            this.mobile = builder.mobile;
            this.nickName = builder.nickName;
            this.notificationMode = builder.notificationMode;
            this.parentUid = builder.parentUid;
            this.roleIdList = builder.roleIdList;
            this.roleNameList = builder.roleNameList;
            this.signatureMethod = builder.signatureMethod;
            this.state = builder.state;
            this.uid = builder.uid;
            this.userId = builder.userId;
            this.webhook = builder.webhook;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static User create() {
            return builder().build();
        }

        /**
         * @return curExecuteCount
         */
        public Long getCurExecuteCount() {
            return this.curExecuteCount;
        }

        /**
         * @return curResultCount
         */
        public Long getCurResultCount() {
            return this.curResultCount;
        }

        /**
         * @return dingRobot
         */
        public String getDingRobot() {
            return this.dingRobot;
        }

        /**
         * @return email
         */
        public String getEmail() {
            return this.email;
        }

        /**
         * @return lastLoginTime
         */
        public String getLastLoginTime() {
            return this.lastLoginTime;
        }

        /**
         * @return maxExecuteCount
         */
        public Long getMaxExecuteCount() {
            return this.maxExecuteCount;
        }

        /**
         * @return maxResultCount
         */
        public Long getMaxResultCount() {
            return this.maxResultCount;
        }

        /**
         * @return mobile
         */
        public String getMobile() {
            return this.mobile;
        }

        /**
         * @return nickName
         */
        public String getNickName() {
            return this.nickName;
        }

        /**
         * @return notificationMode
         */
        public String getNotificationMode() {
            return this.notificationMode;
        }

        /**
         * @return parentUid
         */
        public Long getParentUid() {
            return this.parentUid;
        }

        /**
         * @return roleIdList
         */
        public RoleIdList getRoleIdList() {
            return this.roleIdList;
        }

        /**
         * @return roleNameList
         */
        public RoleNameList getRoleNameList() {
            return this.roleNameList;
        }

        /**
         * @return signatureMethod
         */
        public String getSignatureMethod() {
            return this.signatureMethod;
        }

        /**
         * @return state
         */
        public String getState() {
            return this.state;
        }

        /**
         * @return uid
         */
        public String getUid() {
            return this.uid;
        }

        /**
         * @return userId
         */
        public String getUserId() {
            return this.userId;
        }

        /**
         * @return webhook
         */
        public String getWebhook() {
            return this.webhook;
        }

        public static final class Builder {
            private Long curExecuteCount; 
            private Long curResultCount; 
            private String dingRobot; 
            private String email; 
            private String lastLoginTime; 
            private Long maxExecuteCount; 
            private Long maxResultCount; 
            private String mobile; 
            private String nickName; 
            private String notificationMode; 
            private Long parentUid; 
            private RoleIdList roleIdList; 
            private RoleNameList roleNameList; 
            private String signatureMethod; 
            private String state; 
            private String uid; 
            private String userId; 
            private String webhook; 

            private Builder() {
            } 

            private Builder(User model) {
                this.curExecuteCount = model.curExecuteCount;
                this.curResultCount = model.curResultCount;
                this.dingRobot = model.dingRobot;
                this.email = model.email;
                this.lastLoginTime = model.lastLoginTime;
                this.maxExecuteCount = model.maxExecuteCount;
                this.maxResultCount = model.maxResultCount;
                this.mobile = model.mobile;
                this.nickName = model.nickName;
                this.notificationMode = model.notificationMode;
                this.parentUid = model.parentUid;
                this.roleIdList = model.roleIdList;
                this.roleNameList = model.roleNameList;
                this.signatureMethod = model.signatureMethod;
                this.state = model.state;
                this.uid = model.uid;
                this.userId = model.userId;
                this.webhook = model.webhook;
            } 

            /**
             * <p>The number of queries on the current day.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder curExecuteCount(Long curExecuteCount) {
                this.curExecuteCount = curExecuteCount;
                return this;
            }

            /**
             * <p>The number of queried rows on the current day.</p>
             * 
             * <strong>example:</strong>
             * <p>28</p>
             */
            public Builder curResultCount(Long curResultCount) {
                this.curResultCount = curResultCount;
                return this;
            }

            /**
             * <p>The DingTalk chatbot used to receive message notifications.</p>
             * <blockquote>
             * <ul>
             * <li>If you have configured a DingTalk chatbot in the <strong>Notification</strong> settings by clicking the profile picture in the upper-right corner of the console, this parameter is returned.</li>
             * <li>If you have not configured a DingTalk chatbot, this parameter is not returned.</li>
             * </ul>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p><a href="https://XXX.dingtalk.com/robot/send?access_token=">https://XXX.dingtalk.com/robot/send?access_token=</a>***</p>
             */
            public Builder dingRobot(String dingRobot) {
                this.dingRobot = dingRobot;
                return this;
            }

            /**
             * <p>The email address used to receive message notifications.</p>
             * <blockquote>
             * <ul>
             * <li>If you have configured an email address in the <strong>Notification</strong> settings by clicking the profile picture in the upper-right corner of the console, this parameter is returned.</li>
             * <li>If you have not configured an email address, this parameter is not returned.</li>
             * </ul>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>Uesr_email</p>
             */
            public Builder email(String email) {
                this.email = email;
                return this;
            }

            /**
             * <p>The time when the user last logged on to the console.</p>
             * 
             * <strong>example:</strong>
             * <p>2021-11-08 11:26:21</p>
             */
            public Builder lastLoginTime(String lastLoginTime) {
                this.lastLoginTime = lastLoginTime;
                return this;
            }

            /**
             * <p>The maximum number of queries on the current day.</p>
             * 
             * <strong>example:</strong>
             * <p>2000</p>
             */
            public Builder maxExecuteCount(Long maxExecuteCount) {
                this.maxExecuteCount = maxExecuteCount;
                return this;
            }

            /**
             * <p>The maximum number of queried rows on the current day.</p>
             * 
             * <strong>example:</strong>
             * <p>10000</p>
             */
            public Builder maxResultCount(Long maxResultCount) {
                this.maxResultCount = maxResultCount;
                return this;
            }

            /**
             * <p>The mobile phone number of the user.</p>
             * <blockquote>
             * <ul>
             * <li>If you have configured a mobile phone number in the <strong>Notification</strong> settings by clicking the profile picture in the upper-right corner of the console, this parameter is returned.</li>
             * <li>If you have not configured a mobile phone number, this parameter is not returned.</li>
             * </ul>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>1389223****</p>
             */
            public Builder mobile(String mobile) {
                this.mobile = mobile;
                return this;
            }

            /**
             * <p>The nickname of the user.</p>
             * 
             * <strong>example:</strong>
             * <p>User_NickName</p>
             */
            public Builder nickName(String nickName) {
                this.nickName = nickName;
                return this;
            }

            /**
             * <p>The notification methods. Multiple values may be returned. Valid values:</p>
             * <ul>
             * <li><strong>SMS</strong>: text message</li>
             * <li><strong>EMAIL</strong>: email</li>
             * <li><strong>DINGDING</strong>: DingTalk</li>
             * <li><strong>DINGROBOT</strong>: DingTalk chatbot</li>
             * <li><strong>WEBHOOK</strong>: webhook</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>EMAIL</p>
             */
            public Builder notificationMode(String notificationMode) {
                this.notificationMode = notificationMode;
                return this;
            }

            /**
             * <p>The UID of the Alibaba Cloud account.</p>
             * <blockquote>
             * <p>A single Alibaba Cloud account UID can contain multiple RAM user UIDs.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>140692647406****</p>
             */
            public Builder parentUid(Long parentUid) {
                this.parentUid = parentUid;
                return this;
            }

            /**
             * RoleIdList.
             */
            public Builder roleIdList(RoleIdList roleIdList) {
                this.roleIdList = roleIdList;
                return this;
            }

            /**
             * RoleNameList.
             */
            public Builder roleNameList(RoleNameList roleNameList) {
                this.roleNameList = roleNameList;
                return this;
            }

            /**
             * <p>The signature method for the webhook. Valid values:</p>
             * <ul>
             * <li><strong>NONE</strong>: no signature</li>
             * <li><strong>HMAC_SHA1</strong>: HMAC_SHA1</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>NONE</p>
             */
            public Builder signatureMethod(String signatureMethod) {
                this.signatureMethod = signatureMethod;
                return this;
            }

            /**
             * <p>The user state. Valid values:</p>
             * <ul>
             * <li><strong>NORMAL</strong>: normal</li>
             * <li><strong>DISABLE</strong>: disabled</li>
             * <li><strong>DELETE</strong>: deleted</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>NORMAL</p>
             */
            public Builder state(String state) {
                this.state = state;
                return this;
            }

            /**
             * <p>The UID of the target user.</p>
             * 
             * <strong>example:</strong>
             * <p>22275482072787****</p>
             */
            public Builder uid(String uid) {
                this.uid = uid;
                return this;
            }

            /**
             * <p>The user ID.</p>
             * 
             * <strong>example:</strong>
             * <p>51****</p>
             */
            public Builder userId(String userId) {
                this.userId = userId;
                return this;
            }

            /**
             * <p>The webhook used to receive message notifications.</p>
             * <blockquote>
             * <ul>
             * <li>If you have configured a webhook, the system sends message notifications to the specified URL when notifications are generated in DMS.</li>
             * <li>If you have not configured a webhook, this parameter is not returned.</li>
             * </ul>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p><a href="http://dms-XXX.aliyun.com:8">http://dms-XXX.aliyun.com:8</a>***</p>
             */
            public Builder webhook(String webhook) {
                this.webhook = webhook;
                return this;
            }

            public User build() {
                return new User(this);
            } 

        } 

    }
}
