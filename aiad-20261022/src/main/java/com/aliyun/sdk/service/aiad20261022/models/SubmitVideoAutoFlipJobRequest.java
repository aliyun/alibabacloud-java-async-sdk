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
 * {@link SubmitVideoAutoFlipJobRequest} extends {@link RequestModel}
 *
 * <p>SubmitVideoAutoFlipJobRequest</p>
 */
public class SubmitVideoAutoFlipJobRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    @com.aliyun.core.annotation.Validation(maxLength = 128)
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MediaId")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 128, minLength = 1)
    private String mediaId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OutputHeight")
    @com.aliyun.core.annotation.Validation(required = true, minimum = 1)
    private Integer outputHeight;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OutputWidth")
    @com.aliyun.core.annotation.Validation(required = true, minimum = 1)
    private Integer outputWidth;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UserData")
    @com.aliyun.core.annotation.Validation(maxLength = 8192)
    private String userData;

    private SubmitVideoAutoFlipJobRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.clientToken = builder.clientToken;
        this.mediaId = builder.mediaId;
        this.outputHeight = builder.outputHeight;
        this.outputWidth = builder.outputWidth;
        this.userData = builder.userData;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitVideoAutoFlipJobRequest create() {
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
     * @return outputHeight
     */
    public Integer getOutputHeight() {
        return this.outputHeight;
    }

    /**
     * @return outputWidth
     */
    public Integer getOutputWidth() {
        return this.outputWidth;
    }

    /**
     * @return userData
     */
    public String getUserData() {
        return this.userData;
    }

    public static final class Builder extends Request.Builder<SubmitVideoAutoFlipJobRequest, Builder> {
        private String regionId; 
        private String clientToken; 
        private String mediaId; 
        private Integer outputHeight; 
        private Integer outputWidth; 
        private String userData; 

        private Builder() {
            super();
        } 

        private Builder(SubmitVideoAutoFlipJobRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.clientToken = request.clientToken;
            this.mediaId = request.mediaId;
            this.outputHeight = request.outputHeight;
            this.outputWidth = request.outputWidth;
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
         * <p>The client token for idempotent submission. Keep the same value for retries of the same logical request, and use a new value for a new request. Maximum of 128 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>be732f4a-e217-4d88-a8b2-7c235e56168c</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The media asset ID of the source video. The video must be accessible to the current caller and in the Normal state. The file size must be greater than 0 and not exceed the current media asset size limit of 5 GiB. URLs are not accepted. The value cannot be blank or contain control characters. The length is 1 to 128 characters.</p>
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
         * <p>The height of the output video in pixels. This parameter is required and must be a positive integer. No default value. This parameter is not limited to portrait orientation or a 9:16 aspect ratio. Minimum value: 1.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1920</p>
         */
        public Builder outputHeight(Integer outputHeight) {
            this.putQueryParameter("OutputHeight", outputHeight);
            this.outputHeight = outputHeight;
            return this;
        }

        /**
         * <p>The width of the output video in pixels. This parameter is required and must be a positive integer. No default value. Minimum value: 1.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1080</p>
         */
        public Builder outputWidth(Integer outputWidth) {
            this.putQueryParameter("OutputWidth", outputWidth);
            this.outputWidth = outputWidth;
            return this;
        }

        /**
         * <p>The custom data in the JSON object string format, which can be retrieved when you query the job. Omit NotifyAddress or leave it empty. Maximum of 8,192 characters.</p>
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
        public SubmitVideoAutoFlipJobRequest build() {
            return new SubmitVideoAutoFlipJobRequest(this);
        } 

    } 

}
