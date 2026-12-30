// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.promotion20161220.models;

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
 * {@link SaveCodeCommonUseLogRequest} extends {@link RequestModel}
 *
 * <p>SaveCodeCommonUseLogRequest</p>
 */
public class SaveCodeCommonUseLogRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("codeId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long codeId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("memo")
    private String memo;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("usedAliyunId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long usedAliyunId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("usedScene")
    @com.aliyun.core.annotation.Validation(required = true)
    private String usedScene;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("usedTime")
    @com.aliyun.core.annotation.Validation(required = true)
    private String usedTime;

    private SaveCodeCommonUseLogRequest(Builder builder) {
        super(builder);
        this.codeId = builder.codeId;
        this.memo = builder.memo;
        this.usedAliyunId = builder.usedAliyunId;
        this.usedScene = builder.usedScene;
        this.usedTime = builder.usedTime;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SaveCodeCommonUseLogRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return codeId
     */
    public Long getCodeId() {
        return this.codeId;
    }

    /**
     * @return memo
     */
    public String getMemo() {
        return this.memo;
    }

    /**
     * @return usedAliyunId
     */
    public Long getUsedAliyunId() {
        return this.usedAliyunId;
    }

    /**
     * @return usedScene
     */
    public String getUsedScene() {
        return this.usedScene;
    }

    /**
     * @return usedTime
     */
    public String getUsedTime() {
        return this.usedTime;
    }

    public static final class Builder extends Request.Builder<SaveCodeCommonUseLogRequest, Builder> {
        private Long codeId; 
        private String memo; 
        private Long usedAliyunId; 
        private String usedScene; 
        private String usedTime; 

        private Builder() {
            super();
        } 

        private Builder(SaveCodeCommonUseLogRequest request) {
            super(request);
            this.codeId = request.codeId;
            this.memo = request.memo;
            this.usedAliyunId = request.usedAliyunId;
            this.usedScene = request.usedScene;
            this.usedTime = request.usedTime;
        } 

        /**
         * <p>This parameter is required.</p>
         */
        public Builder codeId(Long codeId) {
            this.putQueryParameter("codeId", codeId);
            this.codeId = codeId;
            return this;
        }

        /**
         * memo.
         */
        public Builder memo(String memo) {
            this.putQueryParameter("memo", memo);
            this.memo = memo;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         */
        public Builder usedAliyunId(Long usedAliyunId) {
            this.putQueryParameter("usedAliyunId", usedAliyunId);
            this.usedAliyunId = usedAliyunId;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         */
        public Builder usedScene(String usedScene) {
            this.putQueryParameter("usedScene", usedScene);
            this.usedScene = usedScene;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         */
        public Builder usedTime(String usedTime) {
            this.putQueryParameter("usedTime", usedTime);
            this.usedTime = usedTime;
            return this;
        }

        @Override
        public SaveCodeCommonUseLogRequest build() {
            return new SaveCodeCommonUseLogRequest(this);
        } 

    } 

}
