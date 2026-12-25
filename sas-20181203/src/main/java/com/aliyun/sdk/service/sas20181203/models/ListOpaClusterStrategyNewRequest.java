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
 * {@link ListOpaClusterStrategyNewRequest} extends {@link RequestModel}
 *
 * <p>ListOpaClusterStrategyNewRequest</p>
 */
public class ListOpaClusterStrategyNewRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CurrentPage")
    private Integer currentPage;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ImageName")
    private java.util.List<String> imageName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Label")
    private java.util.List<String> label;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StrategyName")
    private java.util.List<String> strategyName;

    private ListOpaClusterStrategyNewRequest(Builder builder) {
        super(builder);
        this.currentPage = builder.currentPage;
        this.imageName = builder.imageName;
        this.label = builder.label;
        this.pageSize = builder.pageSize;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.strategyName = builder.strategyName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListOpaClusterStrategyNewRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return currentPage
     */
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    /**
     * @return imageName
     */
    public java.util.List<String> getImageName() {
        return this.imageName;
    }

    /**
     * @return label
     */
    public java.util.List<String> getLabel() {
        return this.label;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return strategyName
     */
    public java.util.List<String> getStrategyName() {
        return this.strategyName;
    }

    public static final class Builder extends Request.Builder<ListOpaClusterStrategyNewRequest, Builder> {
        private Integer currentPage; 
        private java.util.List<String> imageName; 
        private java.util.List<String> label; 
        private Integer pageSize; 
        private Long resourceDirectoryAccountId; 
        private java.util.List<String> strategyName; 

        private Builder() {
            super();
        } 

        private Builder(ListOpaClusterStrategyNewRequest request) {
            super(request);
            this.currentPage = request.currentPage;
            this.imageName = request.imageName;
            this.label = request.label;
            this.pageSize = request.pageSize;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.strategyName = request.strategyName;
        } 

        /**
         * <p>The page number during paging in a paged query.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder currentPage(Integer currentPage) {
            this.putQueryParameter("CurrentPage", currentPage);
            this.currentPage = currentPage;
            return this;
        }

        /**
         * <p>The list of image names.</p>
         */
        public Builder imageName(java.util.List<String> imageName) {
            this.putQueryParameter("ImageName", imageName);
            this.imageName = imageName;
            return this;
        }

        /**
         * <p>The list of labels.</p>
         */
        public Builder label(java.util.List<String> label) {
            this.putQueryParameter("Label", label);
            this.label = label;
            return this;
        }

        /**
         * <p>The number of entries to display on the current page during paging in a paged query.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
         * <blockquote>
         * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>127608589417****</p>
         */
        public Builder resourceDirectoryAccountId(Long resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        /**
         * <p>The Policy Name.</p>
         */
        public Builder strategyName(java.util.List<String> strategyName) {
            this.putQueryParameter("StrategyName", strategyName);
            this.strategyName = strategyName;
            return this;
        }

        @Override
        public ListOpaClusterStrategyNewRequest build() {
            return new ListOpaClusterStrategyNewRequest(this);
        } 

    } 

}
