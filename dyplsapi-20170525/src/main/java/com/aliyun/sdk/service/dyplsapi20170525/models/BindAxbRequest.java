// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dyplsapi20170525.models;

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
 * {@link BindAxbRequest} extends {@link RequestModel}
 *
 * <p>BindAxbRequest</p>
 */
public class BindAxbRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ASRModelId")
    private String ASRModelId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ASRStatus")
    private Boolean ASRStatus;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CallDisplayType")
    private Integer callDisplayType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CallRestrict")
    private String callRestrict;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CallTimeout")
    @com.aliyun.core.annotation.Validation(maximum = 180)
    private Integer callTimeout;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DtmfConfig")
    private String dtmfConfig;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ExpectCity")
    private String expectCity;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Expiration")
    @com.aliyun.core.annotation.Validation(required = true)
    private String expiration;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IsRecordingEnabled")
    private Boolean isRecordingEnabled;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OutId")
    private String outId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OutOrderId")
    private String outOrderId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerId")
    private Long ownerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PhoneNoA")
    @com.aliyun.core.annotation.Validation(required = true)
    private String phoneNoA;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PhoneNoB")
    private String phoneNoB;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PhoneNoX")
    private String phoneNoX;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PoolKey")
    private String poolKey;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerAccount")
    private String resourceOwnerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerId")
    private Long resourceOwnerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RingConfig")
    private String ringConfig;

    private BindAxbRequest(Builder builder) {
        super(builder);
        this.ASRModelId = builder.ASRModelId;
        this.ASRStatus = builder.ASRStatus;
        this.callDisplayType = builder.callDisplayType;
        this.callRestrict = builder.callRestrict;
        this.callTimeout = builder.callTimeout;
        this.dtmfConfig = builder.dtmfConfig;
        this.expectCity = builder.expectCity;
        this.expiration = builder.expiration;
        this.isRecordingEnabled = builder.isRecordingEnabled;
        this.outId = builder.outId;
        this.outOrderId = builder.outOrderId;
        this.ownerId = builder.ownerId;
        this.phoneNoA = builder.phoneNoA;
        this.phoneNoB = builder.phoneNoB;
        this.phoneNoX = builder.phoneNoX;
        this.poolKey = builder.poolKey;
        this.resourceOwnerAccount = builder.resourceOwnerAccount;
        this.resourceOwnerId = builder.resourceOwnerId;
        this.ringConfig = builder.ringConfig;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static BindAxbRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return ASRModelId
     */
    public String getASRModelId() {
        return this.ASRModelId;
    }

    /**
     * @return ASRStatus
     */
    public Boolean getASRStatus() {
        return this.ASRStatus;
    }

    /**
     * @return callDisplayType
     */
    public Integer getCallDisplayType() {
        return this.callDisplayType;
    }

    /**
     * @return callRestrict
     */
    public String getCallRestrict() {
        return this.callRestrict;
    }

    /**
     * @return callTimeout
     */
    public Integer getCallTimeout() {
        return this.callTimeout;
    }

    /**
     * @return dtmfConfig
     */
    public String getDtmfConfig() {
        return this.dtmfConfig;
    }

    /**
     * @return expectCity
     */
    public String getExpectCity() {
        return this.expectCity;
    }

    /**
     * @return expiration
     */
    public String getExpiration() {
        return this.expiration;
    }

    /**
     * @return isRecordingEnabled
     */
    public Boolean getIsRecordingEnabled() {
        return this.isRecordingEnabled;
    }

    /**
     * @return outId
     */
    public String getOutId() {
        return this.outId;
    }

    /**
     * @return outOrderId
     */
    public String getOutOrderId() {
        return this.outOrderId;
    }

    /**
     * @return ownerId
     */
    public Long getOwnerId() {
        return this.ownerId;
    }

    /**
     * @return phoneNoA
     */
    public String getPhoneNoA() {
        return this.phoneNoA;
    }

    /**
     * @return phoneNoB
     */
    public String getPhoneNoB() {
        return this.phoneNoB;
    }

    /**
     * @return phoneNoX
     */
    public String getPhoneNoX() {
        return this.phoneNoX;
    }

    /**
     * @return poolKey
     */
    public String getPoolKey() {
        return this.poolKey;
    }

    /**
     * @return resourceOwnerAccount
     */
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    /**
     * @return resourceOwnerId
     */
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    /**
     * @return ringConfig
     */
    public String getRingConfig() {
        return this.ringConfig;
    }

    public static final class Builder extends Request.Builder<BindAxbRequest, Builder> {
        private String ASRModelId; 
        private Boolean ASRStatus; 
        private Integer callDisplayType; 
        private String callRestrict; 
        private Integer callTimeout; 
        private String dtmfConfig; 
        private String expectCity; 
        private String expiration; 
        private Boolean isRecordingEnabled; 
        private String outId; 
        private String outOrderId; 
        private Long ownerId; 
        private String phoneNoA; 
        private String phoneNoB; 
        private String phoneNoX; 
        private String poolKey; 
        private String resourceOwnerAccount; 
        private Long resourceOwnerId; 
        private String ringConfig; 

        private Builder() {
            super();
        } 

        private Builder(BindAxbRequest request) {
            super(request);
            this.ASRModelId = request.ASRModelId;
            this.ASRStatus = request.ASRStatus;
            this.callDisplayType = request.callDisplayType;
            this.callRestrict = request.callRestrict;
            this.callTimeout = request.callTimeout;
            this.dtmfConfig = request.dtmfConfig;
            this.expectCity = request.expectCity;
            this.expiration = request.expiration;
            this.isRecordingEnabled = request.isRecordingEnabled;
            this.outId = request.outId;
            this.outOrderId = request.outOrderId;
            this.ownerId = request.ownerId;
            this.phoneNoA = request.phoneNoA;
            this.phoneNoB = request.phoneNoB;
            this.phoneNoX = request.phoneNoX;
            this.poolKey = request.poolKey;
            this.resourceOwnerAccount = request.resourceOwnerAccount;
            this.resourceOwnerId = request.resourceOwnerId;
            this.ringConfig = request.ringConfig;
        } 

        /**
         * <p>The ID of the ASR model. Valid values:</p>
         * <ul>
         * <li><p>7ee372834d2f4cc7ac0d0ab2d0ae1aac: General-Telephone-Mandarin Chinese model ID.</p>
         * </li>
         * <li><p>9b4afe3d224e4fa3bf963697113e2f77: General-Telephone-Cantonese model ID.</p>
         * </li>
         * <li><p>3655a6cb94764145a1f9a38a3c3b3b4b: General-Telephone-Regional Accent model ID.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>7ee372834d2f4cc7ac0d0ab2d0ae1aac</p>
         */
        public Builder ASRModelId(String ASRModelId) {
            this.putQueryParameter("ASRModelId", ASRModelId);
            this.ASRModelId = ASRModelId;
            return this;
        }

        /**
         * <p>Specifies whether to enable the Automatic Speech Recognition (ASR) feature. Valid values:</p>
         * <ul>
         * <li><strong>false</strong>: Disables the ASR feature. This is the default value.</li>
         * <li><strong>true</strong>: Enables the ASR feature.</li>
         * </ul>
         * <blockquote>
         * <p>After you enable this feature, speech in a call can be converted to text. You can obtain the text content along with the recording file. You can download the speech-to-text results in the call records. The text results are billed at CNY 0.060 per minute.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder ASRStatus(Boolean ASRStatus) {
            this.putQueryParameter("ASRStatus", ASRStatus);
            this.ASRStatus = ASRStatus;
            return this;
        }

        /**
         * <p>The number display logic in the binding relationship. Set the value to <strong>1</strong>, which indicates that both the caller and the callee see the intermediate Number X.</p>
         * <blockquote>
         * <p>Due to carrier regulatory restrictions, the setting to display the real number during a call does not take effect.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder callDisplayType(Integer callDisplayType) {
            this.putQueryParameter("CallDisplayType", callDisplayType);
            this.callDisplayType = callDisplayType;
            return this;
        }

        /**
         * <p>The status of the single call restriction. Valid values:</p>
         * <ul>
         * <li><strong>CONTROL_AX_DISABLE</strong>: Number A cannot call Number X.</li>
         * <li><strong>CONTROL_BX_DISABLE</strong>: Number B cannot call Number X.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CONTROL_AX_DISABLE</p>
         */
        public Builder callRestrict(String callRestrict) {
            this.putQueryParameter("CallRestrict", callRestrict);
            this.callRestrict = callRestrict;
            return this;
        }

        /**
         * <p>The ringback duration. Unit: seconds. Valid values: 5 to 20.</p>
         * 
         * <strong>example:</strong>
         * <p>15</p>
         */
        public Builder callTimeout(Integer callTimeout) {
            this.putQueryParameter("CallTimeout", callTimeout);
            this.callTimeout = callTimeout;
            return this;
        }

        /**
         * <p>The Dual-Tone Multi-Frequency (DTMF) key configuration. This parameter is used when binding an AXB intermediate number. You can configure the following items:</p>
         * <ul>
         * <li>endCallIvrPhoneNo: The playback target, Number A or Number B.</li>
         * <li>waitingDtmfTime: The maximum waiting duration after the first audio file is played. The maximum duration is 30 seconds.</li>
         * <li>maxLoop  dtmf: The maximum number of times the first audio file is looped when the key press does not match. The maximum number of loops is 5.</li>
         * <li>step1File: The name of the first audio file.</li>
         * <li>step2File: The name of the second audio file.</li>
         * <li>validKey: The valid key values. For example, 1,2 allows only two valid key values, separated by a comma (,).</li>
         * <li>waitingEndCall: The carrier hang-up waiting duration. The maximum waiting duration is 10 seconds.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{
         *     &quot;endCallIvrPhoneNo&quot;:&quot;A&quot;,
         *     &quot;waitingDtmfTime&quot;:10,
         *     &quot;maxLoop&quot;:3,
         *     &quot;step1File&quot;:&quot;62ab72f8-4750-4234-859e-e8d678c0cad3-flow_tts_test_1.wav&quot;,
         *     &quot;step2File&quot;:&quot;62ab72f8-4750-4234-859e-e8d678c0cad3-flow_tts_test_2.wav&quot;,
         *     &quot;validKey&quot;:&quot;1,2&quot;,
         *     &quot;waitingEndCall&quot;:2
         * }</p>
         */
        public Builder dtmfConfig(String dtmfConfig) {
            this.putQueryParameter("DtmfConfig", dtmfConfig);
            this.dtmfConfig = dtmfConfig;
            return this;
        }

        /**
         * <p>The specified city for selecting Number X.</p>
         * <blockquote>
         * <ul>
         * <li>If the specified number pool does not have a Number X in the specified city, or if the <strong>ExpectCity</strong> parameter is not specified, the system randomly assigns a number from another city in the specified number pool as Number X.</li>
         * <li>If the Number X allocation mode is set to <strong>strict match mode</strong>, the system assigns a number from the city to which Number A belongs by default. If no number is available in that city, the binding fails. For more information about the number allocation mode, see <a href="https://www.alibabacloud.com/help/en/pnp/user-guide/manage-phone-number-pools#section-st9-xl1-l3c">Configure a number pool</a>.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>Beijing</p>
         */
        public Builder expectCity(String expectCity) {
            this.putQueryParameter("ExpectCity", expectCity);
            this.expectCity = expectCity;
            return this;
        }

        /**
         * <p>The expiration time of the number binding.</p>
         * <blockquote>
         * <ul>
         * <li>The expiration time must be at least 1 minute later than the current binding time, accurate to seconds.</li>
         * <li>You can manually unbind the numbers at any time before the binding expires.</li>
         * <li>If you unbind the numbers during an active call, the current call is not affected.</li>
         * </ul>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2021-09-05 12:00:00</p>
         */
        public Builder expiration(String expiration) {
            this.putQueryParameter("Expiration", expiration);
            this.expiration = expiration;
            return this;
        }

        /**
         * <p>Specifies whether to enable the call recording feature. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Enables call recording.</li>
         * <li><strong>false</strong>: Disables call recording. This is the default value.</li>
         * </ul>
         * <blockquote>
         * <p>After you enable the call recording feature, you can play and download voice files in the call records. Recording files are billed at CNY 0.010 per minute.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder isRecordingEnabled(Boolean isRecordingEnabled) {
            this.putQueryParameter("IsRecordingEnabled", isRecordingEnabled);
            this.isRecordingEnabled = isRecordingEnabled;
            return this;
        }

        /**
         * <p>The external business extension field. This parameter is returned in the receipt message of the call record.</p>
         * 
         * <strong>example:</strong>
         * <p>abcdef</p>
         */
        public Builder outId(String outId) {
            this.putQueryParameter("OutId", outId);
            this.outId = outId;
            return this;
        }

        /**
         * <p>The external business ID.</p>
         * 
         * <strong>example:</strong>
         * <p>34553330****</p>
         */
        public Builder outOrderId(String outOrderId) {
            this.putQueryParameter("OutOrderId", outOrderId);
            this.outOrderId = outOrderId;
            return this;
        }

        /**
         * OwnerId.
         */
        public Builder ownerId(Long ownerId) {
            this.putQueryParameter("OwnerId", ownerId);
            this.ownerId = ownerId;
            return this;
        }

        /**
         * <p>Number A of the AXB intermediate number.</p>
         * <blockquote>
         * <ul>
         * <li>Number A can be a <strong>mobile phone number</strong> or a <strong>landline number</strong>. For a landline number, include the area code without a hyphen between the area code and the landline number.</li>
         * <li>If your business requires modifying a bound number, you can call the <a href="https://help.aliyun.com/document_detail/110253.html">UpdateSubscription</a> operation. You can bind or unbind numbers in the console, but modifying bound numbers is not supported in the console.</li>
         * </ul>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>139****0000</p>
         */
        public Builder phoneNoA(String phoneNoA) {
            this.putQueryParameter("PhoneNoA", phoneNoA);
            this.phoneNoA = phoneNoA;
            return this;
        }

        /**
         * <p>Number B of the AXB intermediate number.</p>
         * <blockquote>
         * <ul>
         * <li>Number B can be a <strong>mobile phone number</strong> or a <strong>landline number</strong>. For a landline number, include the area code without a hyphen between the area code and the landline number.</li>
         * <li>If your business requires modifying a bound number, you can call the <a href="https://help.aliyun.com/document_detail/110253.html">UpdateSubscription</a> operation. You can bind or unbind numbers in the console, but modifying bound numbers is not supported in the console.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>136****0000</p>
         */
        public Builder phoneNoB(String phoneNoB) {
            this.putQueryParameter("PhoneNoB", phoneNoB);
            this.phoneNoB = phoneNoB;
            return this;
        }

        /**
         * <p>Number X of the AXB intermediate number.</p>
         * <p>Number X is a <a href="https://dyplsnext.console.aliyun.com/numberbuy">private number that you have purchased</a> in the console.</p>
         * <blockquote>
         * <ul>
         * <li>If you do not specify Number X, the system randomly selects a number from the specified number pool based on the <strong>ExpectCity</strong> parameter value as Number X.</li>
         * <li>If the specified number pool does not have a Number X in the specified city, or if the <strong>ExpectCity</strong> parameter is not specified, the system randomly assigns a number from another city in the specified number pool as Number X.</li>
         * <li>If the Number X allocation mode is set to <strong>strict match mode</strong>, the system assigns a number from the city to which Number A belongs by default. If no number is available in that city, the binding fails. For more information about the number allocation mode, see <a href="https://www.alibabacloud.com/help/en/pnp/user-guide/manage-phone-number-pools#section-st9-xl1-l3c">Configure a number pool</a>.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>171****1893</p>
         */
        public Builder phoneNoX(String phoneNoX) {
            this.putQueryParameter("PhoneNoX", phoneNoX);
            this.phoneNoX = phoneNoX;
            return this;
        }

        /**
         * <p>The key of the number pool.</p>
         * <blockquote>
         * <p>You can obtain the <strong>number pool key</strong> on the <a href="https://dyplsnext.console.aliyun.com/number-pool">Number Pool Management</a> page in the Phone Number privacy protection console.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>FC10000016848****</p>
         */
        public Builder poolKey(String poolKey) {
            this.putQueryParameter("PoolKey", poolKey);
            this.poolKey = poolKey;
            return this;
        }

        /**
         * ResourceOwnerAccount.
         */
        public Builder resourceOwnerAccount(String resourceOwnerAccount) {
            this.putQueryParameter("ResourceOwnerAccount", resourceOwnerAccount);
            this.resourceOwnerAccount = resourceOwnerAccount;
            return this;
        }

        /**
         * ResourceOwnerId.
         */
        public Builder resourceOwnerId(Long resourceOwnerId) {
            this.putQueryParameter("ResourceOwnerId", resourceOwnerId);
            this.resourceOwnerId = resourceOwnerId;
            return this;
        }

        /**
         * <p>The color ringtone configuration. After the AXB intermediate number is attached, this parameter specifies the enterprise color ringtone played when Number X is called. You must specify the <strong>ringtone field</strong> and the <strong>color ringtone encoding</strong> for this parameter.</p>
         * <p><strong>Ringtone fields</strong>:</p>
         * <ul>
         * <li>AXBRing_A: The ringtone Settings before Number A calls Number X and the call is connected.</li>
         * <li>AXBRing_B: The ringtone Settings before Number B calls Number X and the call is connected.</li>
         * <li>AXBRing_A_PICKUP: The ringtone Settings after Number A calls Number X and the call is connected.</li>
         * <li>AXBRing_B_PICKUP: The ringtone Settings after Number B calls Number X and the call is connected.</li>
         * </ul>
         * <p><strong>Color ringtone encoding</strong>: You can obtain the enterprise color ringtone encoding on the <a href="https://dyplsnext.console.aliyun.com/number-pool/ringtone?resType=1">Enterprise Color Ringtone Management</a> page in the Phone Number privacy protection console.</p>
         * <p><strong>Example</strong>: To set the ringtone before Number B calls Number X and the call is connected, enter &quot;AXBRing_B&quot;: &quot;1000****1&quot;.</p>
         * <blockquote>
         * <p>The enterprise color ringtone configured at the attachment level takes precedence. If it is not configured or does not take effect, the color ringtone configured at the number pool level is used.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>{
         *       &quot;AXBRing_B&quot;: &quot;1000<strong><strong>1&quot;,
         *       &quot;AXBRing_A&quot;: &quot;1000</strong></strong>1&quot;
         * }</p>
         */
        public Builder ringConfig(String ringConfig) {
            this.putQueryParameter("RingConfig", ringConfig);
            this.ringConfig = ringConfig;
            return this;
        }

        @Override
        public BindAxbRequest build() {
            return new BindAxbRequest(this);
        } 

    } 

}
