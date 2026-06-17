package com.tjb.tms.system.service.impl;

import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.tjb.tms.common.PageQuery;
import com.tjb.tms.common.PageResult;
import com.tjb.tms.system.entity.Site;
import com.tjb.tms.system.mapper.SiteMapper;
import com.tjb.tms.system.service.SiteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * @author tjb
 */
@Service
@RequiredArgsConstructor
public class SiteServiceImpl implements SiteService {
    private final SiteMapper siteMapper;

    @Override
    public PageResult<Site> page(PageQuery query) {
        Page<Site> page = siteMapper.paginate(
            Page.of(query.getPageNumber(), query.getPageSize()),
            QueryWrapper.create()
        );
        return PageResult.of(page.getRecords(), page.getTotalRow(), page.getPageSize(), page.getPageNumber());
    }

    @Override
    public void add(Site site) { siteMapper.insert(site); }

    @Override
    public void update(Site site) { siteMapper.update(site); }

    @Override
    public void delete(Integer id) { siteMapper.deleteById(id); }
}
