// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.aiad20261022.models;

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
 * {@link SubmitVideoSuperResolutionJobRequest} extends {@link RequestModel}
 *
 * <p>SubmitVideoSuperResolutionJobRequest</p>
 */
public class SubmitVideoSuperResolutionJobRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AlgoType")
    private String algoType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    @com.aliyun.core.annotation.Validation(maxLength = 128)
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MediaId")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 128, minLength = 1)
    private String mediaId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Strength")
    private String strength;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TargetResolution")
    private Integer targetResolution;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UserData")
    @com.aliyun.core.annotation.Validation(maxLength = 8192)
    private String userData;

    private SubmitVideoSuperResolutionJobRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.algoType = builder.algoType;
        this.clientToken = builder.clientToken;
        this.mediaId = builder.mediaId;
        this.strength = builder.strength;
        this.targetResolution = builder.targetResolution;
        this.userData = builder.userData;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitVideoSuperResolutionJobRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return algoType
     */
    public String getAlgoType() {
        return this.algoType;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return mediaId
     */
    public String getMediaId() {
        return this.mediaId;
    }

    /**
     * @return strength
     */
    public String getStrength() {
        return this.strength;
    }

    /**
     * @return targetResolution
     */
    public Integer getTargetResolution() {
        return this.targetResolution;
    }

    /**
     * @return userData
     */
    public String getUserData() {
        return this.userData;
    }

    public static final class Builder extends Request.Builder<SubmitVideoSuperResolutionJobRequest, Builder> {
        private String regionId; 
        private String algoType; 
        private String clientToken; 
        private String mediaId; 
        private String strength; 
        private Integer targetResolution; 
        private String userData; 

        private Builder() {
            super();
        } 

        private Builder(SubmitVideoSuperResolutionJobRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.algoType = request.algoType;
            this.clientToken = request.clientToken;
            this.mediaId = request.mediaId;
            this.strength = request.strength;
            this.targetResolution = request.targetResolution;
            this.userData = request.userData;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The algorithm tier. This parameter is case-sensitive. If this parameter is not specified or is set to null, the default value is standard. Valid values: standard and pro.</p>
         * 
         * <strong>example:</strong>
         * <p>pro</p>
         */
        public Builder algoType(String algoType) {
            this.putQueryParameter("AlgoType", algoType);
            this.algoType = algoType;
            return this;
        }

        /**
         * <p>The idempotence token. The token can be up to 128 characters in length and cannot contain control characters. Reuse the original value for retries. Even if other parameters change, the same token returns the task ID of the first submission. Use a new value when creating a new task.</p>
         * 
         * <strong>example:</strong>
         * <p>0ea79ae9-c1fd-4a98-b051-e254e7a3b427</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The media asset ID of the source video. The video must be accessible to the current caller and in the Normal state. The file size must be greater than 0 and not exceed the current media asset size limit of 5 GiB. URLs are not accepted. The value cannot be empty or contain control characters. The length must be 1 to 128 characters.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>29fe30a0efa971f1ae2a7937aca6df02</p>
         */
        public Builder mediaId(String mediaId) {
            this.putQueryParameter("MediaId", mediaId);
            this.mediaId = mediaId;
            return this;
        }

        /**
         * <p>The enhancement strength. This parameter applies only when AlgoType is set to pro. If this parameter is omitted or set to null, the default value is mid. If AlgoType is set to standard, you must omit this parameter or set it to null. Valid values: low, mid, and high.</p>
         * 
         * <strong>example:</strong>
         * <p>mid</p>
         */
        public Builder strength(String strength) {
            this.putQueryParameter("Strength", strength);
            this.strength = strength;
            return this;
        }

        /**
         * <p>The pixel count for the short side of the output video. The long side is scaled proportionally. If this parameter is not specified or is set to null, the default value is 1080. Valid values: 720, 1080, and 1440.</p>
         * 
         * <strong>example:</strong>
         * <p>1080</p>
         */
        public Builder targetResolution(Integer targetResolution) {
            this.putQueryParameter("TargetResolution", targetResolution);
            this.targetResolution = targetResolution;
            return this;
        }

        /**
         * <p>The custom data. Serialize a JSON object into a string with a maximum length of 8,192 characters. You can retrieve this value when querying the task. This operation does not support callbacks. Omit NotifyAddress.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;campaign&quot;:&quot;spring-demo&quot;}</p>
         */
        public Builder userData(String userData) {
            this.putQueryParameter("UserData", userData);
            this.userData = userData;
            return this;
        }

        @Override
        public SubmitVideoSuperResolutionJobRequest build() {
            return new SubmitVideoSuperResolutionJobRequest(this);
        } 

    } 

}
