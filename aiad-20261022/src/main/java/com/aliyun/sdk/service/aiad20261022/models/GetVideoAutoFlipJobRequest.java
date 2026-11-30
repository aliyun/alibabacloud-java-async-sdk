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
 * {@link GetVideoAutoFlipJobRequest} extends {@link RequestModel}
 *
 * <p>GetVideoAutoFlipJobRequest</p>
 */
public class GetVideoAutoFlipJobRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("JobId")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 64, minLength = 1)
    private String jobId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("YikeLang")
    private String yikeLang;

    private GetVideoAutoFlipJobRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.jobId = builder.jobId;
        this.yikeLang = builder.yikeLang;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetVideoAutoFlipJobRequest create() {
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
     * @return jobId
     */
    public String getJobId() {
        return this.jobId;
    }

    /**
     * @return yikeLang
     */
    public String getYikeLang() {
        return this.yikeLang;
    }

    public static final class Builder extends Request.Builder<GetVideoAutoFlipJobRequest, Builder> {
        private String regionId; 
        private String jobId; 
        private String yikeLang; 

        private Builder() {
            super();
        } 

        private Builder(GetVideoAutoFlipJobRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.jobId = request.jobId;
            this.yikeLang = request.yikeLang;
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
         * <p>Submit 返回的任务 ID，不能为空白或含控制字符。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>vaf_4e1aa349c07c417fa307a8d0792ea6ee</p>
         */
        public Builder jobId(String jobId) {
            this.putQueryParameter("JobId", jobId);
            this.jobId = jobId;
            return this;
        }

        /**
         * <p>可选的展示错误语言，例如 zh-CN、en-US；只影响展示文案，不改变错误码或任务状态。</p>
         * 
         * <strong>example:</strong>
         * <p>zh-CN</p>
         */
        public Builder yikeLang(String yikeLang) {
            this.putQueryParameter("YikeLang", yikeLang);
            this.yikeLang = yikeLang;
            return this;
        }

        @Override
        public GetVideoAutoFlipJobRequest build() {
            return new GetVideoAutoFlipJobRequest(this);
        } 

    } 

}
