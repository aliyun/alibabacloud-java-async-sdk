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
         * <p>The upload record ID, which can be used to confirm the upload or reference the file.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>upl_5811457b1f3949239c7183159b67a2ec</p>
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
