// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link ExecStrategyRequest} extends {@link RequestModel}
 *
 * <p>ExecStrategyRequest</p>
 */
public class ExecStrategyRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ExecAction")
    private String execAction;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StrategyId")
    private Integer strategyId;

    private ExecStrategyRequest(Builder builder) {
        super(builder);
        this.execAction = builder.execAction;
        this.lang = builder.lang;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.strategyId = builder.strategyId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ExecStrategyRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return execAction
     */
    public String getExecAction() {
        return this.execAction;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return strategyId
     */
    public Integer getStrategyId() {
        return this.strategyId;
    }

    public static final class Builder extends Request.Builder<ExecStrategyRequest, Builder> {
        private String execAction; 
        private String lang; 
        private Long resourceDirectoryAccountId; 
        private Integer strategyId; 

        private Builder() {
            super();
        } 

        private Builder(ExecStrategyRequest request) {
            super(request);
            this.execAction = request.execAction;
            this.lang = request.lang;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.strategyId = request.strategyId;
        } 

        /**
         * <p>Specifies the action for this execution. Default value: <strong>exec</strong>. Valid values:</p>
         * <ul>
         * <li><strong>exec</strong>: execute</li>
         * <li><strong>terminate</strong>: stop</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>terminate</p>
         */
        public Builder execAction(String execAction) {
            this.putQueryParameter("ExecAction", execAction);
            this.execAction = execAction;
            return this;
        }

        /**
         * <p>Specifies the language of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
         * <ul>
         * <li><strong>zh</strong>: Chinese.</li>
         * <li><strong>en</strong>: English.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * ResourceDirectoryAccountId.
         */
        public Builder resourceDirectoryAccountId(Long resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        /**
         * <p>The ID of the baseline check policy.</p>
         * <blockquote>
         * <p>You can call the <a href="~~DescribeStrategy~~">DescribeStrategy</a> operation to query the ID.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>215421</p>
         */
        public Builder strategyId(Integer strategyId) {
            this.putQueryParameter("StrategyId", strategyId);
            this.strategyId = strategyId;
            return this;
        }

        @Override
        public ExecStrategyRequest build() {
            return new ExecStrategyRequest(this);
        } 

    } 

}
