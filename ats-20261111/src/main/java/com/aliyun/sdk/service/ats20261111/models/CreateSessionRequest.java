// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ats20261111.models;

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
 * {@link CreateSessionRequest} extends {@link RequestModel}
 *
 * <p>CreateSessionRequest</p>
 */
public class CreateSessionRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 128, minLength = 1)
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ModelTier")
    private String modelTier;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ThinkingOption")
    private String thinkingOption;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Title")
    @com.aliyun.core.annotation.Validation(maxLength = 255, minLength = 1)
    private String title;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WorkspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    private CreateSessionRequest(Builder builder) {
        super(builder);
        this.clientToken = builder.clientToken;
        this.modelTier = builder.modelTier;
        this.thinkingOption = builder.thinkingOption;
        this.title = builder.title;
        this.workspaceId = builder.workspaceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateSessionRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return modelTier
     */
    public String getModelTier() {
        return this.modelTier;
    }

    /**
     * @return thinkingOption
     */
    public String getThinkingOption() {
        return this.thinkingOption;
    }

    /**
     * @return title
     */
    public String getTitle() {
        return this.title;
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static final class Builder extends Request.Builder<CreateSessionRequest, Builder> {
        private String clientToken; 
        private String modelTier; 
        private String thinkingOption; 
        private String title; 
        private String workspaceId; 

        private Builder() {
            super();
        } 

        private Builder(CreateSessionRequest request) {
            super(request);
            this.clientToken = request.clientToken;
            this.modelTier = request.modelTier;
            this.thinkingOption = request.thinkingOption;
            this.title = request.title;
            this.workspaceId = request.workspaceId;
        } 

        /**
         * <p>调用方为每次新建生成的幂等标识，1–128 个字符，禁止 U+0000–U+001F 和 U+007F。同一次创建重试须沿用。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>create-login-001</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>会话的新任务使用的模型档位。省略时采用当前部署的默认档位。</p>
         * 
         * <strong>example:</strong>
         * <p>fast</p>
         */
        public Builder modelTier(String modelTier) {
            this.putQueryParameter("ModelTier", modelTier);
            this.modelTier = modelTier;
            return this;
        }

        /**
         * <p>模型档位下的思考选项。省略时采用该档默认值，可用组合由当前部署决定。</p>
         * 
         * <strong>example:</strong>
         * <p>high</p>
         */
        public Builder thinkingOption(String thinkingOption) {
            this.putQueryParameter("ThinkingOption", thinkingOption);
            this.thinkingOption = thinkingOption;
            return this;
        }

        /**
         * <p>用户输入的非空白会话标题。创建时省略则采用默认标题。</p>
         * 
         * <strong>example:</strong>
         * <p>登录测试</p>
         */
        public Builder title(String title) {
            this.putQueryParameter("Title", title);
            this.title = title;
            return this;
        }

        /**
         * <p>从授权工作空间配置或 ListWorkspaces 取得的 UUID。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>10508330-906a-4b02-94e8-665fe94085a1</p>
         */
        public Builder workspaceId(String workspaceId) {
            this.putQueryParameter("WorkspaceId", workspaceId);
            this.workspaceId = workspaceId;
            return this;
        }

        @Override
        public CreateSessionRequest build() {
            return new CreateSessionRequest(this);
        } 

    } 

}
