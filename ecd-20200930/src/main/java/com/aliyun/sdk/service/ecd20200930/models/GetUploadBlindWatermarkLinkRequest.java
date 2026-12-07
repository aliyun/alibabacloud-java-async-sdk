// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ecd20200930.models;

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
 * {@link GetUploadBlindWatermarkLinkRequest} extends {@link RequestModel}
 *
 * <p>GetUploadBlindWatermarkLinkRequest</p>
 */
public class GetUploadBlindWatermarkLinkRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FileName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String fileName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    private GetUploadBlindWatermarkLinkRequest(Builder builder) {
        super(builder);
        this.fileName = builder.fileName;
        this.regionId = builder.regionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetUploadBlindWatermarkLinkRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return fileName
     */
    public String getFileName() {
        return this.fileName;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    public static final class Builder extends Request.Builder<GetUploadBlindWatermarkLinkRequest, Builder> {
        private String fileName; 
        private String regionId; 

        private Builder() {
            super();
        } 

        private Builder(GetUploadBlindWatermarkLinkRequest request) {
            super(request);
            this.fileName = request.fileName;
            this.regionId = request.regionId;
        } 

        /**
         * <p>The name of the blind watermark file to be uploaded.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>watermark-demo.png</p>
         */
        public Builder fileName(String fileName) {
            this.putQueryParameter("FileName", fileName);
            this.fileName = fileName;
            return this;
        }

        /**
         * <p>The region ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        @Override
        public GetUploadBlindWatermarkLinkRequest build() {
            return new GetUploadBlindWatermarkLinkRequest(this);
        } 

    } 

}
