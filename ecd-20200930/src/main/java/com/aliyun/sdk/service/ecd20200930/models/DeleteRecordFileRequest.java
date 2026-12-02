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
 * {@link DeleteRecordFileRequest} extends {@link RequestModel}
 *
 * <p>DeleteRecordFileRequest</p>
 */
public class DeleteRecordFileRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FileNames")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<String> fileNames;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    private DeleteRecordFileRequest(Builder builder) {
        super(builder);
        this.fileNames = builder.fileNames;
        this.regionId = builder.regionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteRecordFileRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return fileNames
     */
    public java.util.List<String> getFileNames() {
        return this.fileNames;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    public static final class Builder extends Request.Builder<DeleteRecordFileRequest, Builder> {
        private java.util.List<String> fileNames; 
        private String regionId; 

        private Builder() {
            super();
        } 

        private Builder(DeleteRecordFileRequest request) {
            super(request);
            this.fileNames = request.fileNames;
            this.regionId = request.regionId;
        } 

        /**
         * <p>The list of screen recording file names to delete.</p>
         * <p>This parameter is required.</p>
         */
        public Builder fileNames(java.util.List<String> fileNames) {
            this.putQueryParameter("FileNames", fileNames);
            this.fileNames = fileNames;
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
        public DeleteRecordFileRequest build() {
            return new DeleteRecordFileRequest(this);
        } 

    } 

}
