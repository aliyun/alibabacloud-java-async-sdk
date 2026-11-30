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
         * <p>幂等提交键；同一次逻辑请求重试保持不变，新请求换新值。具体必填性见本行。</p>
         * 
         * <strong>example:</strong>
         * <p>video-order-0001</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>源视频媒资 ID。必须是当前调用身份可访问的、状态 Normal 的视频；文件大小大于 0 且不超过当前媒资大小上限（文档为 5 GiB）。不接受 URL。不能为空白或含控制字符。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>12f4b480d91a71f1bf8af6e7e57a6002</p>
         */
        public Builder mediaId(String mediaId) {
            this.putQueryParameter("MediaId", mediaId);
            this.mediaId = mediaId;
            return this;
        }

        /**
         * <p>输出视频高度（像素），必填正整数；无默认值。不限于竖屏或 9:16 比例。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>720</p>
         */
        public Builder outputHeight(Integer outputHeight) {
            this.putQueryParameter("OutputHeight", outputHeight);
            this.outputHeight = outputHeight;
            return this;
        }

        /**
         * <p>输出视频宽度（像素），必填正整数；无默认值。比例和实际处理能力由下游决定。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>640</p>
         */
        public Builder outputWidth(Integer outputWidth) {
            this.putQueryParameter("OutputWidth", outputWidth);
            this.outputWidth = outputWidth;
            return this;
        }

        /**
         * <p>可选 JSON 对象字符串，最大 8192 字符，保存并在任务查询中回传；不能传非空 NotifyAddress（不支持回调）。</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;BizOrderId&quot;:&quot;order-0001&quot;}</p>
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
