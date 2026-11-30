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
 * {@link GetLoginTokenRequest} extends {@link RequestModel}
 *
 * <p>GetLoginTokenRequest</p>
 */
public class GetLoginTokenRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AreaSite")
    private String areaSite;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AuthenticationCode")
    private String authenticationCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AvailableFeatures")
    private java.util.Map<String, String> availableFeatures;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Channel")
    private String channel;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CipherEndUserId")
    private String cipherEndUserId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CipherPassword")
    private String cipherPassword;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String clientId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientName")
    private String clientName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientOS")
    private String clientOS;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientType")
    private String clientType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientVersion")
    private String clientVersion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CurrentStage")
    private String currentStage;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DeviceInvitationCode")
    private String deviceInvitationCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DirectoryId")
    private String directoryId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EncryptedFingerPrintData")
    private String encryptedFingerPrintData;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EncryptedKey")
    private String encryptedKey;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EncryptedPassword")
    private String encryptedPassword;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndUserId")
    private String endUserId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FingerPrintData")
    private String fingerPrintData;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IdpId")
    private String idpId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ImageUrl")
    private String imageUrl;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("KeepAlive")
    private Boolean keepAlive;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("KeepAliveToken")
    private String keepAliveToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LoginIdentifier")
    private String loginIdentifier;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LoginName")
    private String loginName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MfaType")
    private String mfaType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NetworkType")
    private String networkType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NewPassword")
    private String newPassword;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OfficeSiteId")
    private String officeSiteId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OldPassword")
    private String oldPassword;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Password")
    @com.aliyun.core.annotation.Validation(maxLength = 500, minLength = 1)
    private String password;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Phone")
    private String phone;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PhoneVerifyCode")
    private String phoneVerifyCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProfileRegion")
    private String profileRegion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SessionId")
    private String sessionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SsoExtendsCookies")
    private String ssoExtendsCookies;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SsoSessionToken")
    private String ssoSessionToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TokenCode")
    private String tokenCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UmidToken")
    private String umidToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Uuid")
    private String uuid;

    private GetLoginTokenRequest(Builder builder) {
        super(builder);
        this.areaSite = builder.areaSite;
        this.authenticationCode = builder.authenticationCode;
        this.availableFeatures = builder.availableFeatures;
        this.channel = builder.channel;
        this.cipherEndUserId = builder.cipherEndUserId;
        this.cipherPassword = builder.cipherPassword;
        this.clientId = builder.clientId;
        this.clientName = builder.clientName;
        this.clientOS = builder.clientOS;
        this.clientType = builder.clientType;
        this.clientVersion = builder.clientVersion;
        this.currentStage = builder.currentStage;
        this.deviceInvitationCode = builder.deviceInvitationCode;
        this.directoryId = builder.directoryId;
        this.encryptedFingerPrintData = builder.encryptedFingerPrintData;
        this.encryptedKey = builder.encryptedKey;
        this.encryptedPassword = builder.encryptedPassword;
        this.endUserId = builder.endUserId;
        this.fingerPrintData = builder.fingerPrintData;
        this.idpId = builder.idpId;
        this.imageUrl = builder.imageUrl;
        this.keepAlive = builder.keepAlive;
        this.keepAliveToken = builder.keepAliveToken;
        this.loginIdentifier = builder.loginIdentifier;
        this.loginName = builder.loginName;
        this.mfaType = builder.mfaType;
        this.networkType = builder.networkType;
        this.newPassword = builder.newPassword;
        this.officeSiteId = builder.officeSiteId;
        this.oldPassword = builder.oldPassword;
        this.password = builder.password;
        this.phone = builder.phone;
        this.phoneVerifyCode = builder.phoneVerifyCode;
        this.profileRegion = builder.profileRegion;
        this.regionId = builder.regionId;
        this.sessionId = builder.sessionId;
        this.ssoExtendsCookies = builder.ssoExtendsCookies;
        this.ssoSessionToken = builder.ssoSessionToken;
        this.tokenCode = builder.tokenCode;
        this.umidToken = builder.umidToken;
        this.uuid = builder.uuid;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetLoginTokenRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return areaSite
     */
    public String getAreaSite() {
        return this.areaSite;
    }

    /**
     * @return authenticationCode
     */
    public String getAuthenticationCode() {
        return this.authenticationCode;
    }

    /**
     * @return availableFeatures
     */
    public java.util.Map<String, String> getAvailableFeatures() {
        return this.availableFeatures;
    }

    /**
     * @return channel
     */
    public String getChannel() {
        return this.channel;
    }

    /**
     * @return cipherEndUserId
     */
    public String getCipherEndUserId() {
        return this.cipherEndUserId;
    }

    /**
     * @return cipherPassword
     */
    public String getCipherPassword() {
        return this.cipherPassword;
    }

    /**
     * @return clientId
     */
    public String getClientId() {
        return this.clientId;
    }

    /**
     * @return clientName
     */
    public String getClientName() {
        return this.clientName;
    }

    /**
     * @return clientOS
     */
    public String getClientOS() {
        return this.clientOS;
    }

    /**
     * @return clientType
     */
    public String getClientType() {
        return this.clientType;
    }

    /**
     * @return clientVersion
     */
    public String getClientVersion() {
        return this.clientVersion;
    }

    /**
     * @return currentStage
     */
    public String getCurrentStage() {
        return this.currentStage;
    }

    /**
     * @return deviceInvitationCode
     */
    public String getDeviceInvitationCode() {
        return this.deviceInvitationCode;
    }

    /**
     * @return directoryId
     */
    public String getDirectoryId() {
        return this.directoryId;
    }

    /**
     * @return encryptedFingerPrintData
     */
    public String getEncryptedFingerPrintData() {
        return this.encryptedFingerPrintData;
    }

    /**
     * @return encryptedKey
     */
    public String getEncryptedKey() {
        return this.encryptedKey;
    }

    /**
     * @return encryptedPassword
     */
    public String getEncryptedPassword() {
        return this.encryptedPassword;
    }

    /**
     * @return endUserId
     */
    public String getEndUserId() {
        return this.endUserId;
    }

    /**
     * @return fingerPrintData
     */
    public String getFingerPrintData() {
        return this.fingerPrintData;
    }

    /**
     * @return idpId
     */
    public String getIdpId() {
        return this.idpId;
    }

    /**
     * @return imageUrl
     */
    public String getImageUrl() {
        return this.imageUrl;
    }

    /**
     * @return keepAlive
     */
    public Boolean getKeepAlive() {
        return this.keepAlive;
    }

    /**
     * @return keepAliveToken
     */
    public String getKeepAliveToken() {
        return this.keepAliveToken;
    }

    /**
     * @return loginIdentifier
     */
    public String getLoginIdentifier() {
        return this.loginIdentifier;
    }

    /**
     * @return loginName
     */
    public String getLoginName() {
        return this.loginName;
    }

    /**
     * @return mfaType
     */
    public String getMfaType() {
        return this.mfaType;
    }

    /**
     * @return networkType
     */
    public String getNetworkType() {
        return this.networkType;
    }

    /**
     * @return newPassword
     */
    public String getNewPassword() {
        return this.newPassword;
    }

    /**
     * @return officeSiteId
     */
    public String getOfficeSiteId() {
        return this.officeSiteId;
    }

    /**
     * @return oldPassword
     */
    public String getOldPassword() {
        return this.oldPassword;
    }

    /**
     * @return password
     */
    public String getPassword() {
        return this.password;
    }

    /**
     * @return phone
     */
    public String getPhone() {
        return this.phone;
    }

    /**
     * @return phoneVerifyCode
     */
    public String getPhoneVerifyCode() {
        return this.phoneVerifyCode;
    }

    /**
     * @return profileRegion
     */
    public String getProfileRegion() {
        return this.profileRegion;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return sessionId
     */
    public String getSessionId() {
        return this.sessionId;
    }

    /**
     * @return ssoExtendsCookies
     */
    public String getSsoExtendsCookies() {
        return this.ssoExtendsCookies;
    }

    /**
     * @return ssoSessionToken
     */
    public String getSsoSessionToken() {
        return this.ssoSessionToken;
    }

    /**
     * @return tokenCode
     */
    public String getTokenCode() {
        return this.tokenCode;
    }

    /**
     * @return umidToken
     */
    public String getUmidToken() {
        return this.umidToken;
    }

    /**
     * @return uuid
     */
    public String getUuid() {
        return this.uuid;
    }

    public static final class Builder extends Request.Builder<GetLoginTokenRequest, Builder> {
        private String areaSite; 
        private String authenticationCode; 
        private java.util.Map<String, String> availableFeatures; 
        private String channel; 
        private String cipherEndUserId; 
        private String cipherPassword; 
        private String clientId; 
        private String clientName; 
        private String clientOS; 
        private String clientType; 
        private String clientVersion; 
        private String currentStage; 
        private String deviceInvitationCode; 
        private String directoryId; 
        private String encryptedFingerPrintData; 
        private String encryptedKey; 
        private String encryptedPassword; 
        private String endUserId; 
        private String fingerPrintData; 
        private String idpId; 
        private String imageUrl; 
        private Boolean keepAlive; 
        private String keepAliveToken; 
        private String loginIdentifier; 
        private String loginName; 
        private String mfaType; 
        private String networkType; 
        private String newPassword; 
        private String officeSiteId; 
        private String oldPassword; 
        private String password; 
        private String phone; 
        private String phoneVerifyCode; 
        private String profileRegion; 
        private String regionId; 
        private String sessionId; 
        private String ssoExtendsCookies; 
        private String ssoSessionToken; 
        private String tokenCode; 
        private String umidToken; 
        private String uuid; 

        private Builder() {
            super();
        } 

        private Builder(GetLoginTokenRequest request) {
            super(request);
            this.areaSite = request.areaSite;
            this.authenticationCode = request.authenticationCode;
            this.availableFeatures = request.availableFeatures;
            this.channel = request.channel;
            this.cipherEndUserId = request.cipherEndUserId;
            this.cipherPassword = request.cipherPassword;
            this.clientId = request.clientId;
            this.clientName = request.clientName;
            this.clientOS = request.clientOS;
            this.clientType = request.clientType;
            this.clientVersion = request.clientVersion;
            this.currentStage = request.currentStage;
            this.deviceInvitationCode = request.deviceInvitationCode;
            this.directoryId = request.directoryId;
            this.encryptedFingerPrintData = request.encryptedFingerPrintData;
            this.encryptedKey = request.encryptedKey;
            this.encryptedPassword = request.encryptedPassword;
            this.endUserId = request.endUserId;
            this.fingerPrintData = request.fingerPrintData;
            this.idpId = request.idpId;
            this.imageUrl = request.imageUrl;
            this.keepAlive = request.keepAlive;
            this.keepAliveToken = request.keepAliveToken;
            this.loginIdentifier = request.loginIdentifier;
            this.loginName = request.loginName;
            this.mfaType = request.mfaType;
            this.networkType = request.networkType;
            this.newPassword = request.newPassword;
            this.officeSiteId = request.officeSiteId;
            this.oldPassword = request.oldPassword;
            this.password = request.password;
            this.phone = request.phone;
            this.phoneVerifyCode = request.phoneVerifyCode;
            this.profileRegion = request.profileRegion;
            this.regionId = request.regionId;
            this.sessionId = request.sessionId;
            this.ssoExtendsCookies = request.ssoExtendsCookies;
            this.ssoSessionToken = request.ssoSessionToken;
            this.tokenCode = request.tokenCode;
            this.umidToken = request.umidToken;
            this.uuid = request.uuid;
        } 

        /**
         * <p>The regional site.</p>
         * 
         * <strong>example:</strong>
         * <p>ap-southeast-1</p>
         */
        public Builder areaSite(String areaSite) {
            this.putQueryParameter("AreaSite", areaSite);
            this.areaSite = areaSite;
            return this;
        }

        /**
         * <p>The security code generated by the virtual MFA device. This parameter is required when CurrentStage is set to MFAVerify.</p>
         * 
         * <strong>example:</strong>
         * <p>182901</p>
         */
        public Builder authenticationCode(String authenticationCode) {
            this.putQueryParameter("AuthenticationCode", authenticationCode);
            this.authenticationCode = authenticationCode;
            return this;
        }

        /**
         * <p>The features supported by the client.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Business&quot;:&quot;1&quot;}</p>
         */
        public Builder availableFeatures(java.util.Map<String, String> availableFeatures) {
            String availableFeaturesShrink = shrink(availableFeatures, "AvailableFeatures", "json");
            this.putQueryParameter("AvailableFeatures", availableFeaturesShrink);
            this.availableFeatures = availableFeatures;
            return this;
        }

        /**
         * <p>The identifier of the call channel.</p>
         * 
         * <strong>example:</strong>
         * <p>alibaba</p>
         */
        public Builder channel(String channel) {
            this.putQueryParameter("Channel", channel);
            this.channel = channel;
            return this;
        }

        /**
         * <p>The ciphertext of the end user ID.</p>
         * 
         * <strong>example:</strong>
         * <p>H3GAnfrbsHwxNnTqwTTCNmpKWTm4HjC/HjgaNfrB8hwxNN1QWttCnmPKwtM4hjCK3382nfRbshWX+N1Q0tTCNMPkWTMO1jc0HjGA//RB+5WXnnT6WTTc9mPkwtmOHJ0K3++Anf1BsHwx7nTQ0TtcnmPKWT******HJ/aNf1bShWxN71qwTtcNMPK0t24hJc03JGANfrB850X7/tQw5TCNm3kW9mohJc0+JgANfrBSHwxnN1q0TTCNMpkWt2OHj+khj82nf1B8Hw/nN1QWtTcnmPk0TMOHJCKHJgAnFrBSHwX7Nt60tTCNMPKw9MoHjckHjGanF/5sh/XnNtQ05tCNm==</p>
         */
        public Builder cipherEndUserId(String cipherEndUserId) {
            this.putQueryParameter("CipherEndUserId", cipherEndUserId);
            this.cipherEndUserId = cipherEndUserId;
            return this;
        }

        /**
         * <p>The ciphertext of the user password.</p>
         * 
         * <strong>example:</strong>
         * <p>xN******=</p>
         */
        public Builder cipherPassword(String cipherPassword) {
            this.putQueryParameter("CipherPassword", cipherPassword);
            this.cipherPassword = cipherPassword;
            return this;
        }

        /**
         * <p>The unique ID generated by the client.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>05967f80-6f51-46cb-a27c-****</p>
         */
        public Builder clientId(String clientId) {
            this.putQueryParameter("ClientId", clientId);
            this.clientId = clientId;
            return this;
        }

        /**
         * <p>The name of the client.</p>
         * 
         * <strong>example:</strong>
         * <p>HONOR-BRN-HXXB</p>
         */
        public Builder clientName(String clientName) {
            this.putQueryParameter("ClientName", clientName);
            this.clientName = clientName;
            return this;
        }

        /**
         * <p>The operating system of the client.</p>
         * 
         * <strong>example:</strong>
         * <p>windows_&quot;Windows 10 Pro&quot; 10.0 (Build 22631)</p>
         */
        public Builder clientOS(String clientOS) {
            this.putQueryParameter("ClientOS", clientOS);
            this.clientOS = clientOS;
            return this;
        }

        /**
         * <p>The type of the client.</p>
         * 
         * <strong>example:</strong>
         * <p>windows</p>
         */
        public Builder clientType(String clientType) {
            this.putQueryParameter("ClientType", clientType);
            this.clientType = clientType;
            return this;
        }

        /**
         * <p>The client version.</p>
         * 
         * <strong>example:</strong>
         * <p>7.3.0-20240619.143924</p>
         */
        public Builder clientVersion(String clientVersion) {
            this.putQueryParameter("ClientVersion", clientVersion);
            this.clientVersion = clientVersion;
            return this;
        }

        /**
         * <p>The current logon authentication stage. Valid values:</p>
         * <ol>
         * <li>ADPassword: verifies user information. Specify this value when password authentication is used for a convenience account or an AD account.</li>
         * <li>MFABind: binds a virtual MFA device.</li>
         * <li>MFAVerify: verifies the security code generated by the virtual MFA device.</li>
         * <li>TokenVerify: performs client secondary authentication.</li>
         * <li>ChangePassword: changes the user password.</li>
         * <li>KeepAliveVerify: exchanges a valid KeepAliveToken for a LoginToken.</li>
         * <li>PhoneVerifyTenantSelect: selects an enterprise ID for logon in the mobile phone number logon scenario.</li>
         * <li>VerifyForRisk: performs identity verification after a logon risk is identified.</li>
         * </ol>
         * 
         * <strong>example:</strong>
         * <p>SsoTokenLogin</p>
         */
        public Builder currentStage(String currentStage) {
            this.putQueryParameter("CurrentStage", currentStage);
            this.currentStage = currentStage;
            return this;
        }

        /**
         * <p>The device onboarding invitation code.</p>
         * 
         * <strong>example:</strong>
         * <p>12345678</p>
         */
        public Builder deviceInvitationCode(String deviceInvitationCode) {
            this.putQueryParameter("DeviceInvitationCode", deviceInvitationCode);
            this.deviceInvitationCode = deviceInvitationCode;
            return this;
        }

        /**
         * <p>The ID of the office network. This parameter has the same meaning as OfficeSiteId. Stop using DirectoryId and use OfficeSiteId instead. You can specify only one of DirectoryId and OfficeSiteId.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing+dir-j9dd****</p>
         */
        public Builder directoryId(String directoryId) {
            this.putQueryParameter("DirectoryId", directoryId);
            this.directoryId = directoryId;
            return this;
        }

        /**
         * <p>The fingerprint information.</p>
         * <blockquote>
         * <p>This parameter is deprecated.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        public Builder encryptedFingerPrintData(String encryptedFingerPrintData) {
            this.putQueryParameter("EncryptedFingerPrintData", encryptedFingerPrintData);
            this.encryptedFingerPrintData = encryptedFingerPrintData;
            return this;
        }

        /**
         * <p>The ID of the encrypted key.</p>
         * 
         * <strong>example:</strong>
         * <p>4d7****8e90bb0484fc</p>
         */
        public Builder encryptedKey(String encryptedKey) {
            this.putQueryParameter("EncryptedKey", encryptedKey);
            this.encryptedKey = encryptedKey;
            return this;
        }

        /**
         * <p>The encrypted password.</p>
         * 
         * <strong>example:</strong>
         * <p>04d7****8e90bb0484fc;gJ1GLca1vQRRqQbRvByU0A==;5kOWZE7AtbQhki+4LAo69A==</p>
         */
        public Builder encryptedPassword(String encryptedPassword) {
            this.putQueryParameter("EncryptedPassword", encryptedPassword);
            this.encryptedPassword = encryptedPassword;
            return this;
        }

        /**
         * <p>The username of the convenience account or AD domain account. This parameter is required when CurrentStage is set to ADPassword.</p>
         * 
         * <strong>example:</strong>
         * <p>user01</p>
         */
        public Builder endUserId(String endUserId) {
            this.putQueryParameter("EndUserId", endUserId);
            this.endUserId = endUserId;
            return this;
        }

        /**
         * <p>The fingerprint information. This parameter is currently not supported.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        public Builder fingerPrintData(String fingerPrintData) {
            this.putQueryParameter("FingerPrintData", fingerPrintData);
            this.fingerPrintData = fingerPrintData;
            return this;
        }

        /**
         * <p>The ID of the logon authentication service. You can obtain the ID by calling the <a href="~~FindIdpListByLoginIdentifier~~">FindIdpListByLoginIdentifier</a> operation.</p>
         * 
         * <strong>example:</strong>
         * <p>idp-iwntrlbb98q7v****</p>
         */
        public Builder idpId(String idpId) {
            this.putQueryParameter("IdpId", idpId);
            this.idpId = idpId;
            return this;
        }

        /**
         * <p>The image URL.</p>
         * <blockquote>
         * <p>This parameter is deprecated.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        public Builder imageUrl(String imageUrl) {
            this.putQueryParameter("ImageUrl", imageUrl);
            this.imageUrl = imageUrl;
            return this;
        }

        /**
         * <p>Specifies whether to keep the user logged on.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder keepAlive(Boolean keepAlive) {
            this.putQueryParameter("KeepAlive", keepAlive);
            this.keepAlive = keepAlive;
            return this;
        }

        /**
         * <p>The token used to keep the user logged on. After a successful logon and if the user enables the keep-logged-on option, the API returns a KeepAliveToken. Within the validity period of the KeepAliveToken, you can call the GetLoginToken API operation and set CurrentStage to KeepAliveVerify to exchange the KeepAliveToken for a logon token (LoginToken). This parameter is required when CurrentStage is set to KeepAliveVerify.</p>
         * 
         * <strong>example:</strong>
         * <p>00ugamMAoO1+u1MlhmgCeZJ75q094x3H/4kg7ZaTI3f/joVTVPIpJgfv9JFkPLNxnQjblrvsByNas08mc6FtVWvQPOE68fqmt6QMM4UbRtahm8luxEXvicF58qSPXW1hxOtV/Ev6d92VBz2Bck/N4CYyjD0iLocfN8jkBnt231****</p>
         */
        public Builder keepAliveToken(String keepAliveToken) {
            this.putQueryParameter("KeepAliveToken", keepAliveToken);
            this.keepAliveToken = keepAliveToken;
            return this;
        }

        /**
         * <p>The enterprise identifier.</p>
         * 
         * <strong>example:</strong>
         * <p>Fe04****</p>
         */
        public Builder loginIdentifier(String loginIdentifier) {
            this.putQueryParameter("LoginIdentifier", loginIdentifier);
            this.loginIdentifier = loginIdentifier;
            return this;
        }

        /**
         * <p>This parameter is deprecated.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        public Builder loginName(String loginName) {
            this.putQueryParameter("LoginName", loginName);
            this.loginName = loginName;
            return this;
        }

        /**
         * <p>The type of MFA verification.</p>
         * 
         * <strong>example:</strong>
         * <p>TOTP</p>
         */
        public Builder mfaType(String mfaType) {
            this.putQueryParameter("MfaType", mfaType);
            this.mfaType = mfaType;
            return this;
        }

        /**
         * <p>The network connectivity type of the client.</p>
         * 
         * <strong>example:</strong>
         * <p>INTERNET</p>
         */
        public Builder networkType(String networkType) {
            this.putQueryParameter("NetworkType", networkType);
            this.networkType = networkType;
            return this;
        }

        /**
         * <p>The new password. This parameter is required when CurrentStage is set to ChangePassword.</p>
         * 
         * <strong>example:</strong>
         * <p>Admin@1234****</p>
         */
        public Builder newPassword(String newPassword) {
            this.putQueryParameter("NewPassword", newPassword);
            this.newPassword = newPassword;
            return this;
        }

        /**
         * <p>The ID of the office network.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing+dir-j9dd****</p>
         */
        public Builder officeSiteId(String officeSiteId) {
            this.putQueryParameter("OfficeSiteId", officeSiteId);
            this.officeSiteId = officeSiteId;
            return this;
        }

        /**
         * <p>The old password. This parameter is required when CurrentStage is set to ChangePassword.</p>
         * 
         * <strong>example:</strong>
         * <p>Admin@1234****</p>
         */
        public Builder oldPassword(String oldPassword) {
            this.putQueryParameter("OldPassword", oldPassword);
            this.oldPassword = oldPassword;
            return this;
        }

        /**
         * <p>The password of the convenience account or AD domain account. This parameter is required when CurrentStage is set to ADPassword.</p>
         * 
         * <strong>example:</strong>
         * <p>Admin@1234****</p>
         */
        public Builder password(String password) {
            this.putQueryParameter("Password", password);
            this.password = password;
            return this;
        }

        /**
         * <p>The mobile phone number, which is used in the mobile phone number logon scenario.</p>
         * <blockquote>
         * <p>This parameter is not supported for Alibaba Cloud International accounts.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1822727****</p>
         */
        public Builder phone(String phone) {
            this.putQueryParameter("Phone", phone);
            this.phone = phone;
            return this;
        }

        /**
         * <p>The mobile phone verification code, which is used in the mobile phone number logon scenario.</p>
         * <blockquote>
         * <p>This parameter is not supported for Alibaba Cloud International accounts.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>321123</p>
         */
        public Builder phoneVerifyCode(String phoneVerifyCode) {
            this.putQueryParameter("PhoneVerifyCode", phoneVerifyCode);
            this.phoneVerifyCode = phoneVerifyCode;
            return this;
        }

        /**
         * <p>The site to which the tenant belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>cn_hangzhou</p>
         */
        public Builder profileRegion(String profileRegion) {
            this.putQueryParameter("ProfileRegion", profileRegion);
            this.profileRegion = profileRegion;
            return this;
        }

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The session ID for logon.</p>
         * <p>If no virtual MFA device is bound or client secondary authentication is not enabled, you do not need to specify SessionId.
         * If a virtual MFA device is bound or client secondary authentication is enabled, you must specify SessionId in the logon authentication stages after ADPassword. You can obtain SessionId from the response of the convenience account verification, which is the ADPassword stage of the GetLoginToken request.</p>
         * 
         * <strong>example:</strong>
         * <p>c6f3cd91-65fc-4c7b-b189-2a73da0****</p>
         */
        public Builder sessionId(String sessionId) {
            this.putQueryParameter("SessionId", sessionId);
            this.sessionId = sessionId;
            return this;
        }

        /**
         * <p>The cookies for SSO logon, which are used for in-app automatic logon.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        public Builder ssoExtendsCookies(String ssoExtendsCookies) {
            this.putQueryParameter("SsoExtendsCookies", ssoExtendsCookies);
            this.ssoExtendsCookies = ssoExtendsCookies;
            return this;
        }

        /**
         * <p>The logon token in SSO scenarios.</p>
         * 
         * <strong>example:</strong>
         * <p>04d707a6-fb23-44a7-aae7-8e90****</p>
         */
        public Builder ssoSessionToken(String ssoSessionToken) {
            this.putQueryParameter("SsoSessionToken", ssoSessionToken);
            this.ssoSessionToken = ssoSessionToken;
            return this;
        }

        /**
         * <p>The secondary authentication verification code. If client secondary authentication is enabled in the Wuying Workspace Enterprise Edition console and a risk is identified for the current logon user, this verification code is sent to the email address of the end user. This parameter is required when CurrentStage is set to TokenVerify.</p>
         * 
         * <strong>example:</strong>
         * <p>1234***</p>
         */
        public Builder tokenCode(String tokenCode) {
            this.putQueryParameter("TokenCode", tokenCode);
            this.tokenCode = tokenCode;
            return this;
        }

        /**
         * <p>The idempotence check parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>04d707a6-fb23-44a7-aae7-8e90bb04****</p>
         */
        public Builder umidToken(String umidToken) {
            this.putQueryParameter("UmidToken", umidToken);
            this.umidToken = umidToken;
            return this;
        }

        /**
         * <p>The unique identifier of the client. If you use the Wuying client, you can view this parameter in the About dialog box on the client logon page.</p>
         * 
         * <strong>example:</strong>
         * <p>C50973691A6D2BE23F2CDD73B85B****</p>
         */
        public Builder uuid(String uuid) {
            this.putQueryParameter("Uuid", uuid);
            this.uuid = uuid;
            return this;
        }

        @Override
        public GetLoginTokenRequest build() {
            return new GetLoginTokenRequest(this);
        } 

    } 

}
