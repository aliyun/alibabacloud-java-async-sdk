// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.appstream_center20210220.models;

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
 * {@link GetLoginTokenResponseBody} extends {@link TeaModel}
 *
 * <p>GetLoginTokenResponseBody</p>
 */
public class GetLoginTokenResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AccessType")
    private String accessType;

    @com.aliyun.core.annotation.NameInMap("AccountType")
    private String accountType;

    @com.aliyun.core.annotation.NameInMap("AdDomain")
    private String adDomain;

    @com.aliyun.core.annotation.NameInMap("Email")
    private String email;

    @com.aliyun.core.annotation.NameInMap("EndUserId")
    private String endUserId;

    @com.aliyun.core.annotation.NameInMap("IdpId")
    private String idpId;

    @com.aliyun.core.annotation.NameInMap("Industry")
    private String industry;

    @com.aliyun.core.annotation.NameInMap("KeepAliveToken")
    private String keepAliveToken;

    @com.aliyun.core.annotation.NameInMap("Label")
    private String label;

    @com.aliyun.core.annotation.NameInMap("LoginToken")
    private String loginToken;

    @com.aliyun.core.annotation.NameInMap("MfaTypeList")
    private java.util.List<MfaTypeList> mfaTypeList;

    @com.aliyun.core.annotation.NameInMap("NextStage")
    private String nextStage;

    @com.aliyun.core.annotation.NameInMap("NickName")
    private String nickName;

    @com.aliyun.core.annotation.NameInMap("OfficeSites")
    private java.util.List<String> officeSites;

    @com.aliyun.core.annotation.NameInMap("PasswordStrategy")
    private PasswordStrategy passwordStrategy;

    @com.aliyun.core.annotation.NameInMap("Phone")
    private String phone;

    @com.aliyun.core.annotation.NameInMap("Props")
    private java.util.Map<String, String> props;

    @com.aliyun.core.annotation.NameInMap("QrCodePng")
    private String qrCodePng;

    @com.aliyun.core.annotation.NameInMap("Reason")
    private String reason;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("RiskVerifyInfo")
    private RiskVerifyInfo riskVerifyInfo;

    @com.aliyun.core.annotation.NameInMap("Secret")
    private String secret;

    @com.aliyun.core.annotation.NameInMap("SessionId")
    private String sessionId;

    @com.aliyun.core.annotation.NameInMap("TenantAlias")
    private String tenantAlias;

    @com.aliyun.core.annotation.NameInMap("TenantId")
    private Long tenantId;

    @com.aliyun.core.annotation.NameInMap("TenantInfos")
    private java.util.List<TenantInfos> tenantInfos;

    @com.aliyun.core.annotation.NameInMap("VpcRegionId")
    private String vpcRegionId;

    @com.aliyun.core.annotation.NameInMap("WindowDisplayMode")
    private String windowDisplayMode;

    @com.aliyun.core.annotation.NameInMap("WyId")
    private String wyId;

    private GetLoginTokenResponseBody(Builder builder) {
        this.accessType = builder.accessType;
        this.accountType = builder.accountType;
        this.adDomain = builder.adDomain;
        this.email = builder.email;
        this.endUserId = builder.endUserId;
        this.idpId = builder.idpId;
        this.industry = builder.industry;
        this.keepAliveToken = builder.keepAliveToken;
        this.label = builder.label;
        this.loginToken = builder.loginToken;
        this.mfaTypeList = builder.mfaTypeList;
        this.nextStage = builder.nextStage;
        this.nickName = builder.nickName;
        this.officeSites = builder.officeSites;
        this.passwordStrategy = builder.passwordStrategy;
        this.phone = builder.phone;
        this.props = builder.props;
        this.qrCodePng = builder.qrCodePng;
        this.reason = builder.reason;
        this.requestId = builder.requestId;
        this.riskVerifyInfo = builder.riskVerifyInfo;
        this.secret = builder.secret;
        this.sessionId = builder.sessionId;
        this.tenantAlias = builder.tenantAlias;
        this.tenantId = builder.tenantId;
        this.tenantInfos = builder.tenantInfos;
        this.vpcRegionId = builder.vpcRegionId;
        this.windowDisplayMode = builder.windowDisplayMode;
        this.wyId = builder.wyId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetLoginTokenResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accessType
     */
    public String getAccessType() {
        return this.accessType;
    }

    /**
     * @return accountType
     */
    public String getAccountType() {
        return this.accountType;
    }

    /**
     * @return adDomain
     */
    public String getAdDomain() {
        return this.adDomain;
    }

    /**
     * @return email
     */
    public String getEmail() {
        return this.email;
    }

    /**
     * @return endUserId
     */
    public String getEndUserId() {
        return this.endUserId;
    }

    /**
     * @return idpId
     */
    public String getIdpId() {
        return this.idpId;
    }

    /**
     * @return industry
     */
    public String getIndustry() {
        return this.industry;
    }

    /**
     * @return keepAliveToken
     */
    public String getKeepAliveToken() {
        return this.keepAliveToken;
    }

    /**
     * @return label
     */
    public String getLabel() {
        return this.label;
    }

    /**
     * @return loginToken
     */
    public String getLoginToken() {
        return this.loginToken;
    }

    /**
     * @return mfaTypeList
     */
    public java.util.List<MfaTypeList> getMfaTypeList() {
        return this.mfaTypeList;
    }

    /**
     * @return nextStage
     */
    public String getNextStage() {
        return this.nextStage;
    }

    /**
     * @return nickName
     */
    public String getNickName() {
        return this.nickName;
    }

    /**
     * @return officeSites
     */
    public java.util.List<String> getOfficeSites() {
        return this.officeSites;
    }

    /**
     * @return passwordStrategy
     */
    public PasswordStrategy getPasswordStrategy() {
        return this.passwordStrategy;
    }

    /**
     * @return phone
     */
    public String getPhone() {
        return this.phone;
    }

    /**
     * @return props
     */
    public java.util.Map<String, String> getProps() {
        return this.props;
    }

    /**
     * @return qrCodePng
     */
    public String getQrCodePng() {
        return this.qrCodePng;
    }

    /**
     * @return reason
     */
    public String getReason() {
        return this.reason;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return riskVerifyInfo
     */
    public RiskVerifyInfo getRiskVerifyInfo() {
        return this.riskVerifyInfo;
    }

    /**
     * @return secret
     */
    public String getSecret() {
        return this.secret;
    }

    /**
     * @return sessionId
     */
    public String getSessionId() {
        return this.sessionId;
    }

    /**
     * @return tenantAlias
     */
    public String getTenantAlias() {
        return this.tenantAlias;
    }

    /**
     * @return tenantId
     */
    public Long getTenantId() {
        return this.tenantId;
    }

    /**
     * @return tenantInfos
     */
    public java.util.List<TenantInfos> getTenantInfos() {
        return this.tenantInfos;
    }

    /**
     * @return vpcRegionId
     */
    public String getVpcRegionId() {
        return this.vpcRegionId;
    }

    /**
     * @return windowDisplayMode
     */
    public String getWindowDisplayMode() {
        return this.windowDisplayMode;
    }

    /**
     * @return wyId
     */
    public String getWyId() {
        return this.wyId;
    }

    public static final class Builder {
        private String accessType; 
        private String accountType; 
        private String adDomain; 
        private String email; 
        private String endUserId; 
        private String idpId; 
        private String industry; 
        private String keepAliveToken; 
        private String label; 
        private String loginToken; 
        private java.util.List<MfaTypeList> mfaTypeList; 
        private String nextStage; 
        private String nickName; 
        private java.util.List<String> officeSites; 
        private PasswordStrategy passwordStrategy; 
        private String phone; 
        private java.util.Map<String, String> props; 
        private String qrCodePng; 
        private String reason; 
        private String requestId; 
        private RiskVerifyInfo riskVerifyInfo; 
        private String secret; 
        private String sessionId; 
        private String tenantAlias; 
        private Long tenantId; 
        private java.util.List<TenantInfos> tenantInfos; 
        private String vpcRegionId; 
        private String windowDisplayMode; 
        private String wyId; 

        private Builder() {
        } 

        private Builder(GetLoginTokenResponseBody model) {
            this.accessType = model.accessType;
            this.accountType = model.accountType;
            this.adDomain = model.adDomain;
            this.email = model.email;
            this.endUserId = model.endUserId;
            this.idpId = model.idpId;
            this.industry = model.industry;
            this.keepAliveToken = model.keepAliveToken;
            this.label = model.label;
            this.loginToken = model.loginToken;
            this.mfaTypeList = model.mfaTypeList;
            this.nextStage = model.nextStage;
            this.nickName = model.nickName;
            this.officeSites = model.officeSites;
            this.passwordStrategy = model.passwordStrategy;
            this.phone = model.phone;
            this.props = model.props;
            this.qrCodePng = model.qrCodePng;
            this.reason = model.reason;
            this.requestId = model.requestId;
            this.riskVerifyInfo = model.riskVerifyInfo;
            this.secret = model.secret;
            this.sessionId = model.sessionId;
            this.tenantAlias = model.tenantAlias;
            this.tenantId = model.tenantId;
            this.tenantInfos = model.tenantInfos;
            this.vpcRegionId = model.vpcRegionId;
            this.windowDisplayMode = model.windowDisplayMode;
            this.wyId = model.wyId;
        } 

        /**
         * <p>The network connectivity type of the client.</p>
         * 
         * <strong>example:</strong>
         * <p>INTERNET</p>
         */
        public Builder accessType(String accessType) {
            this.accessType = accessType;
            return this;
        }

        /**
         * <p>The account type, which can be a convenience account or an AD domain account.</p>
         * 
         * <strong>example:</strong>
         * <p>ad</p>
         */
        public Builder accountType(String accountType) {
            this.accountType = accountType;
            return this;
        }

        /**
         * <p>The AD office network address.</p>
         * 
         * <strong>example:</strong>
         * <p>easthp***.com</p>
         */
        public Builder adDomain(String adDomain) {
            this.adDomain = adDomain;
            return this;
        }

        /**
         * <p>The email address of the user. It is returned along with the LoginToken after logon.</p>
         * <ul>
         * <li>If the account is a convenience account, the email address specified when the convenience account was created is returned.</li>
         * <li>If the account is an AD domain account, the email address is returned in the following format: username@AD domain name.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>alice***@example.com</p>
         */
        public Builder email(String email) {
            this.email = email;
            return this;
        }

        /**
         * <p>The username of the convenience account or the AD username.</p>
         * 
         * <strong>example:</strong>
         * <p>alice</p>
         */
        public Builder endUserId(String endUserId) {
            this.endUserId = endUserId;
            return this;
        }

        /**
         * <p>The configuration ID of the identity source to which the user belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>idp-7ttvs4ove8bo5***</p>
         */
        public Builder idpId(String idpId) {
            this.idpId = idpId;
            return this;
        }

        /**
         * <blockquote>
         * <p>This parameter is not publicly available.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>edu</p>
         */
        public Builder industry(String industry) {
            this.industry = industry;
            return this;
        }

        /**
         * <p>The token used to keep the user logged on. If the logon is successful and the user enables the keep logged on option, the operation returns the <code>KeepAliveToken</code>. If the keep logged on option is not enabled, an empty value is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>006YwvYMsesWWsDBZnVB+Wq9AvJDVIqOY3YCktvtb7+KxMb3ClnNlV8+l/knhZYrXUmeP06IzkjF+IgcZ3vZKOyMprDyFHjCy1r27FRE/U7+geWCl8iQ+yF8GaCRHfJEkC2+ROs93HkT4tfHxyY1J8W7O7ZQGUC/cdCvm+cCP6FIy73IUuPuVR6PcKYXIp***</p>
         */
        public Builder keepAliveToken(String keepAliveToken) {
            this.keepAliveToken = keepAliveToken;
            return this;
        }

        /**
         * <p>The properties of the convenience account. If the account is an AD domain account, an empty value is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>test:wuying</p>
         */
        public Builder label(String label) {
            this.label = label;
            return this;
        }

        /**
         * <p>The logon token.</p>
         * 
         * <strong>example:</strong>
         * <p>v185fdd7f6d39fa7861981639366085772e150a390a5bb7b43c4e62440d94fc392b945770e1596cebe90085ce0af4d****</p>
         */
        public Builder loginToken(String loginToken) {
            this.loginToken = loginToken;
            return this;
        }

        /**
         * <p>The available MFA verification types when MFA verification is triggered.</p>
         */
        public Builder mfaTypeList(java.util.List<MfaTypeList> mfaTypeList) {
            this.mfaTypeList = mfaTypeList;
            return this;
        }

        /**
         * <p>The expected next stage. For example, if the administrator enables MFA authentication in the Wuying Workspace Enterprise Edition console, after the username and password authentication is passed (that is, after the <code>ADPassword</code> stage), this parameter returns <code>MFAVerify</code>, indicating that MFA authentication is required.</p>
         * <blockquote>
         * <p>For more information about each authentication stage, see the metric description of the <code>CurrentStage</code> request parameter in this operation.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>MFABind</p>
         */
        public Builder nextStage(String nextStage) {
            this.nextStage = nextStage;
            return this;
        }

        /**
         * <p>The nickname of the user.</p>
         * 
         * <strong>example:</strong>
         * <p>user-001</p>
         */
        public Builder nickName(String nickName) {
            this.nickName = nickName;
            return this;
        }

        /**
         * <p>The office network information corresponding to the AD after AD logon.</p>
         */
        public Builder officeSites(java.util.List<String> officeSites) {
            this.officeSites = officeSites;
            return this;
        }

        /**
         * <p>The password policy.</p>
         */
        public Builder passwordStrategy(PasswordStrategy passwordStrategy) {
            this.passwordStrategy = passwordStrategy;
            return this;
        }

        /**
         * <p>The mobile phone number of the convenience account. If the account is an AD domain account, an empty value is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>1826717****</p>
         */
        public Builder phone(String phone) {
            this.phone = phone;
            return this;
        }

        /**
         * <blockquote>
         * <p>This parameter is not publicly available.</p>
         * </blockquote>
         */
        public Builder props(java.util.Map<String, String> props) {
            this.props = props;
            return this;
        }

        /**
         * <p>The QR code of the secret key used to attach a virtual MFA device. Base64 encoding is used. This parameter can be empty and is used in the <code>MFABind</code> stage.</p>
         * <blockquote>
         * <p>For more information about each authentication stage, see the metric description of the <code>CurrentStage</code> request parameter in this operation.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>5OCLLKKOJU5HPBX66H3QCTWY******</p>
         */
        public Builder qrCodePng(String qrCodePng) {
            this.qrCodePng = qrCodePng;
            return this;
        }

        /**
         * <p>The reason for logon failure.</p>
         * 
         * <strong>example:</strong>
         * <p>PasswordExpired</p>
         */
        public Builder reason(String reason) {
            this.reason = reason;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>EEA72491-B731-53D6-83ED-209769D6****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The information related to logon risk identification. If a risk is detected, identity verification is required through the returned email address or mobile phone number.
         * Call the <code>SendVerifyCode</code> operation to send a verification code to the returned mobile phone number or email address, and then call the <code>GetLoginToken</code> operation with the <code>CurrentStage</code> parameter set to <code>VerifyForRisk</code> to verify the identity.</p>
         */
        public Builder riskVerifyInfo(RiskVerifyInfo riskVerifyInfo) {
            this.riskVerifyInfo = riskVerifyInfo;
            return this;
        }

        /**
         * <p>The secret key used to attach a virtual MFA device. This parameter is used in the <code>MFABind</code> stage.</p>
         * <blockquote>
         * <p>For more information about each authentication stage, see the metric description of the <code>CurrentStage</code> request parameter in this operation.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>4JZNSDHDM3T6AZ4G2O5OWXBLLE4P****</p>
         */
        public Builder secret(String secret) {
            this.secret = secret;
            return this;
        }

        /**
         * <p>The session ID. This parameter is returned only when the GetLoginToken operation is called for the first time in the same session. If multiple authentications are required, this parameter must be passed in subsequent stages.</p>
         * 
         * <strong>example:</strong>
         * <p>cc15c91c-821b-4edd-9af2-6df66cc****</p>
         */
        public Builder sessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }

        /**
         * <p>The name of the enterprise identifier for logon.</p>
         * 
         * <strong>example:</strong>
         * <p>Rq201***</p>
         */
        public Builder tenantAlias(String tenantAlias) {
            this.tenantAlias = tenantAlias;
            return this;
        }

        /**
         * <p>The Alibaba Cloud account ID. This parameter is used for hardware terminal identification.</p>
         * 
         * <strong>example:</strong>
         * <p>13747924304****</p>
         */
        public Builder tenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }

        /**
         * <p>The enterprise ID information. In the mobile phone number logon scenario, a single mobile phone number may be authorized to log on to multiple enterprise IDs. In this case, you must pass <code>CurrentState:PhoneVerifyTenantSelect</code> to select one of the enterprise IDs for logon.</p>
         */
        public Builder tenantInfos(java.util.List<TenantInfos> tenantInfos) {
            this.tenantInfos = tenantInfos;
            return this;
        }

        /**
         * <p>The VPC region ID. This parameter is used for private network logon.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        public Builder vpcRegionId(String vpcRegionId) {
            this.vpcRegionId = vpcRegionId;
            return this;
        }

        /**
         * <blockquote>
         * <p>This parameter is not publicly available.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>Windowed</p>
         */
        public Builder windowDisplayMode(String windowDisplayMode) {
            this.windowDisplayMode = windowDisplayMode;
            return this;
        }

        /**
         * <p>The globally unique ID of the user.</p>
         * 
         * <strong>example:</strong>
         * <p>0aba1403b337a***</p>
         */
        public Builder wyId(String wyId) {
            this.wyId = wyId;
            return this;
        }

        public GetLoginTokenResponseBody build() {
            return new GetLoginTokenResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetLoginTokenResponseBody} extends {@link TeaModel}
     *
     * <p>GetLoginTokenResponseBody</p>
     */
    public static class MfaTypeList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Stage")
        private String stage;

        private MfaTypeList(Builder builder) {
            this.name = builder.name;
            this.stage = builder.stage;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MfaTypeList create() {
            return builder().build();
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return stage
         */
        public String getStage() {
            return this.stage;
        }

        public static final class Builder {
            private String name; 
            private String stage; 

            private Builder() {
            } 

            private Builder(MfaTypeList model) {
                this.name = model.name;
                this.stage = model.stage;
            } 

            /**
             * <p>The MFA verification type.</p>
             * 
             * <strong>example:</strong>
             * <p>PHONE</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The value of the CurrentStage parameter after the MFA type is selected.</p>
             * 
             * <strong>example:</strong>
             * <p>MFABindV1</p>
             */
            public Builder stage(String stage) {
                this.stage = stage;
                return this;
            }

            public MfaTypeList build() {
                return new MfaTypeList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetLoginTokenResponseBody} extends {@link TeaModel}
     *
     * <p>GetLoginTokenResponseBody</p>
     */
    public static class PasswordStrategy extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("TenantAlternativeChars")
        private java.util.List<String> tenantAlternativeChars;

        @com.aliyun.core.annotation.NameInMap("TenantPasswordLength")
        private Integer tenantPasswordLength;

        private PasswordStrategy(Builder builder) {
            this.tenantAlternativeChars = builder.tenantAlternativeChars;
            this.tenantPasswordLength = builder.tenantPasswordLength;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PasswordStrategy create() {
            return builder().build();
        }

        /**
         * @return tenantAlternativeChars
         */
        public java.util.List<String> getTenantAlternativeChars() {
            return this.tenantAlternativeChars;
        }

        /**
         * @return tenantPasswordLength
         */
        public Integer getTenantPasswordLength() {
            return this.tenantPasswordLength;
        }

        public static final class Builder {
            private java.util.List<String> tenantAlternativeChars; 
            private Integer tenantPasswordLength; 

            private Builder() {
            } 

            private Builder(PasswordStrategy model) {
                this.tenantAlternativeChars = model.tenantAlternativeChars;
                this.tenantPasswordLength = model.tenantPasswordLength;
            } 

            /**
             * <p>The required password content.</p>
             */
            public Builder tenantAlternativeChars(java.util.List<String> tenantAlternativeChars) {
                this.tenantAlternativeChars = tenantAlternativeChars;
                return this;
            }

            /**
             * <p>The required password length.</p>
             * 
             * <strong>example:</strong>
             * <p>12</p>
             */
            public Builder tenantPasswordLength(Integer tenantPasswordLength) {
                this.tenantPasswordLength = tenantPasswordLength;
                return this;
            }

            public PasswordStrategy build() {
                return new PasswordStrategy(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetLoginTokenResponseBody} extends {@link TeaModel}
     *
     * <p>GetLoginTokenResponseBody</p>
     */
    public static class RiskVerifyInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Email")
        private String email;

        @com.aliyun.core.annotation.NameInMap("LastLockDuration")
        private Long lastLockDuration;

        @com.aliyun.core.annotation.NameInMap("Locked")
        private Boolean locked;

        @com.aliyun.core.annotation.NameInMap("Phone")
        private String phone;

        private RiskVerifyInfo(Builder builder) {
            this.email = builder.email;
            this.lastLockDuration = builder.lastLockDuration;
            this.locked = builder.locked;
            this.phone = builder.phone;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RiskVerifyInfo create() {
            return builder().build();
        }

        /**
         * @return email
         */
        public String getEmail() {
            return this.email;
        }

        /**
         * @return lastLockDuration
         */
        public Long getLastLockDuration() {
            return this.lastLockDuration;
        }

        /**
         * @return locked
         */
        public Boolean getLocked() {
            return this.locked;
        }

        /**
         * @return phone
         */
        public String getPhone() {
            return this.phone;
        }

        public static final class Builder {
            private String email; 
            private Long lastLockDuration; 
            private Boolean locked; 
            private String phone; 

            private Builder() {
            } 

            private Builder(RiskVerifyInfo model) {
                this.email = model.email;
                this.lastLockDuration = model.lastLockDuration;
                this.locked = model.locked;
                this.phone = model.phone;
            } 

            /**
             * <p>The email address used for identity verification.</p>
             * 
             * <strong>example:</strong>
             * <p>ppas***@aliyun.com</p>
             */
            public Builder email(String email) {
                this.email = email;
                return this;
            }

            /**
             * <p>The lock duration. Unit: seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>12000</p>
             */
            public Builder lastLockDuration(Long lastLockDuration) {
                this.lastLockDuration = lastLockDuration;
                return this;
            }

            /**
             * <p>Indicates whether the user is locked.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder locked(Boolean locked) {
                this.locked = locked;
                return this;
            }

            /**
             * <p>The mobile phone number used for identity verification.</p>
             * 
             * <strong>example:</strong>
             * <p>138****1111</p>
             */
            public Builder phone(String phone) {
                this.phone = phone;
                return this;
            }

            public RiskVerifyInfo build() {
                return new RiskVerifyInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetLoginTokenResponseBody} extends {@link TeaModel}
     *
     * <p>GetLoginTokenResponseBody</p>
     */
    public static class TenantInfos extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AccessType")
        private String accessType;

        @com.aliyun.core.annotation.NameInMap("TenantAlias")
        private String tenantAlias;

        private TenantInfos(Builder builder) {
            this.accessType = builder.accessType;
            this.tenantAlias = builder.tenantAlias;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TenantInfos create() {
            return builder().build();
        }

        /**
         * @return accessType
         */
        public String getAccessType() {
            return this.accessType;
        }

        /**
         * @return tenantAlias
         */
        public String getTenantAlias() {
            return this.tenantAlias;
        }

        public static final class Builder {
            private String accessType; 
            private String tenantAlias; 

            private Builder() {
            } 

            private Builder(TenantInfos model) {
                this.accessType = model.accessType;
                this.tenantAlias = model.tenantAlias;
            } 

            /**
             * <p>The network connectivity type of the client.</p>
             * 
             * <strong>example:</strong>
             * <p>INTERNET</p>
             */
            public Builder accessType(String accessType) {
                this.accessType = accessType;
                return this;
            }

            /**
             * <p>The enterprise ID.</p>
             * 
             * <strong>example:</strong>
             * <p>Up830***</p>
             */
            public Builder tenantAlias(String tenantAlias) {
                this.tenantAlias = tenantAlias;
                return this;
            }

            public TenantInfos build() {
                return new TenantInfos(this);
            } 

        } 

    }
}
