import { Divider, ListItemIcon, ListItemText } from '@mui/material'
import React from 'react'
import { useLocation, useNavigate } from 'react-router-dom'

const DrawerList = ({menu, menu2,toggleDrawer}) => {
  const navigate = useNavigate()
  const location = useLocation();

  const handleClick = (path) => {  // ✅ CHANGE 1: param = path (string)
    navigate(path)

    if(toggleDrawer){
      toggleDrawer(false);
    }
  }

  console.log("Location: ",location)

  return (
    <div className='h-full'>
      <div className='flex flex-col justify-between h-full w-[300px] border-r py-5'>
        <div className='space-y-2'>
          {menu.map((item,index) => (  // ✅ CHANGE 2: added key
            <div 
              key={index}  // ✅ CHANGE 3: added key prop
              onClick={() => handleClick(item.path)}  // ✅ CHANGE 4: arrow function + item.path
              className='cursor-pointer pr-9'
            >
              <div className={`${item.path===location.pathname?"bg-primary-color text-secondary-color" : "text-primary-color"}
               flex items-center px-5 py-3 rounded-r-full`}>
                <ListItemIcon>{item.path===location.pathname?item.activeIcon:item.icon}</ListItemIcon>
                <ListItemText>{item.name}</ListItemText>
              </div>
            </div>
          ))}
        </div>

        <div className='space-y-3.5'>
          <Divider/>
          <div className='space-y-2'>
            {menu2.map((item,index) => (  // ✅ Same fix for menu2
              <div 
                key={index}
                onClick={() => handleClick(item.path)}
                className='cursor-pointer pr-9'  // ✅ Added cursor-pointer here too
              >
                <div className={`${item.path===location.pathname?"bg-primary-color text-secondary-color" : "text-primary-color"}
               flex items-center px-5 py-3 rounded-r-full`}>
                <ListItemIcon>{item.path===location.pathname?item.activeIcon:item.icon}</ListItemIcon>
                <ListItemText>{item.name}</ListItemText>
              </div>
              </div>
            ))}
          </div>
        </div>
      </div>
    </div>
  )
}

export default DrawerList
