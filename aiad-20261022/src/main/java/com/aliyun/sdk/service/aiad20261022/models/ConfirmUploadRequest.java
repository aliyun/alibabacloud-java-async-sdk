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
 * {@link ConfirmUploadRequest} extends {@link RequestModel}
 *
 * <p>ConfirmUploadRequest</p>
 */
public class ConfirmUploadRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UploadRecordId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String uploadRecordId;

    private ConfirmUploadRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.uploadRecordId = builder.uploadRecordId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ConfirmUploadRequest create() {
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
     * @return uploadRecordId
     */
    public String getUploadRecordId() {
        return this.uploadRecordId;
    }

    public static final class Builder extends Request.Builder<ConfirmUploadRequest, Builder> {
        private String regionId; 
        private String uploadRecordId; 

        private Builder() {
            super();
        } 

        private Builder(ConfirmUploadRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.uploadRecordId = request.uploadRecordId;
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
         * <p>上传记录业务句柄；值是服务端返回的字符串，不是自增主键。</p>
         * <p>This parameter is required.</p>
         */
        public Builder uploadRecordId(String uploadRecordId) {
            this.putQueryParameter("UploadRecordId", uploadRecordId);
            this.uploadRecordId = uploadRecordId;
            return this;
        }

        @Override
        public ConfirmUploadRequest build() {
            return new ConfirmUploadRequest(this);
        } 

    } 

}
